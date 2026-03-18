package hu.norbi.mybeautifulpremium.service;

import com.querydsl.core.BooleanBuilder;
import hu.norbi.mybeautifulpremium.dto.sale.WarrantySaleSearchRequest;
import hu.norbi.mybeautifulpremium.model.employee.Employee;
import hu.norbi.mybeautifulpremium.model.sale.QWarrantySale;
import hu.norbi.mybeautifulpremium.model.sale.WarrantySale;
import hu.norbi.mybeautifulpremium.model.warranty.Warranty;
import hu.norbi.mybeautifulpremium.repository.sale.WarrantySaleRepository;
import hu.norbi.mybeautifulpremium.security.CurrentUserService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class WarrantySaleService {
    
    private final WarrantySaleRepository warrantySaleRepository;
    private final CurrentUserService  currentUserService;
    private final WarrantyService warrantyService;
    private final EmployeeService employeeService;

    @Transactional
    public WarrantySale createWarrantySale(WarrantySale warrantySale) {
        Warranty warranty = warrantyService.findById(warrantySale.getWarranty().getId());
        Employee employee = employeeService.findByEmployeeCode(Integer.parseInt(currentUserService.getCurrentUserEmployeeCode()));
        if (warrantySale.getDate() == null) {
            warrantySale.setDate(LocalDate.now());
        }
        warrantySale.setWarranty(warranty);
        warrantySale.setEmployee(employee);
        warrantySale.setStore(employee.getStore());
        warrantySale.setCommissionAmount(warranty.getMultiplier() * warranty.getPrice());

        return warrantySaleRepository.save(warrantySale);
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_STORE_ADMIN')")
    public List<WarrantySale> findWarrantySalesByStoreCode(String storeCode) {
        return warrantySaleRepository.findByStoreCode(storeCode);
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_STORE_ADMIN')")
    public List<WarrantySale> findWarrantySalesFromMyStore() {
        return warrantySaleRepository.findByStoreCode(currentUserService.getCurrentUserStoreCode());
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    public List<WarrantySale> findAllWarrantySaleByEmployeeCode(int employeeCode) {
        return warrantySaleRepository.findAllByEmployee(employeeCode);
    }


    public List<WarrantySale> findCurrentUsersWarrantySales(int employeeCode) {
        return warrantySaleRepository.findAllByEmployee(Integer.parseInt(currentUserService.getCurrentUserEmployeeCode()));
    }

    public void deleteCurrentUsersWarrantySale(long id) {
        WarrantySale warrantySale = warrantySaleRepository.findByIdWithEmployee(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "WarrantySale with id " + id + " not found"));

        if(warrantySale.getEmployee().getEmployeeCode() == Integer.parseInt(currentUserService.getCurrentUserEmployeeCode())) {
            warrantySaleRepository.delete(warrantySale);
        }else{
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You are not allowed to delete this WarrantySale");
        }
    }

    public List<WarrantySale> searchWarrantySales(WarrantySaleSearchRequest request) {
        QWarrantySale ws = QWarrantySale.warrantySale;
        BooleanBuilder builder = new BooleanBuilder();

        if (hasAuthority("ROLE_ADMIN")) {
            if (request.storeCode() != null) {
                builder.and(ws.store.storeCode.eq(request.storeCode()));
            }
            if (request.employeeCode() != null) {
                builder.and(ws.employee.employeeCode.eq(request.employeeCode()));
            }
        }else if (hasAuthority("ROLE_STORE_ADMIN")) {
            String currentStoreCode = currentUserService.getCurrentUserStoreCode();

            if (request.storeCode() != null && !currentStoreCode.equals(request.storeCode())) {
                throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You can only search in your own store");
            }

            if (request.employeeCode() != null) {
                try {
                    employeeService.findByEmployeeCodeFromMyStore(request.employeeCode());
                } catch (ResponseStatusException ex) {
                    if (ex.getStatusCode() == HttpStatus.NOT_FOUND) {
                        throw new ResponseStatusException(
                                HttpStatus.FORBIDDEN,
                                "You can only search for employees who belong to your own store"
                        );
                    }
                    throw ex;
                }

                builder.and(ws.employee.employeeCode.eq(request.employeeCode()));
            }

            builder.and(ws.store.storeCode.eq(currentStoreCode));
        }else {
            if (request.storeCode() != null &&
                    !currentUserService.getCurrentUserStoreCode().equals(request.storeCode())) {
                throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You can only search in your own store");
            }

            if ((request.employeeCode() != null) &&
                    (Integer.parseInt(currentUserService.getCurrentUserEmployeeCode()) != request.employeeCode())) {
                throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You can only search your own warranty sales");
            }
            builder.and(ws.store.storeCode.eq(currentUserService.getCurrentUserStoreCode()));
            builder.and(ws.employee.employeeCode.eq(Integer.parseInt(currentUserService.getCurrentUserEmployeeCode())));
        }

        if (request.fromDate() != null) {
            LocalDate toDate = request.toDate() != null ? request.toDate() : request.fromDate();
            builder.and(ws.date.between(request.fromDate(), toDate));
        }

        if (request.warrantyId() != null) {
            builder.and(ws.warranty.id.eq(request.warrantyId()));
        }

        if (request.warrantyTypeId() != null) {
            builder.and(ws.warranty.warrantyType.id.eq(request.warrantyTypeId()));
        }

        if (request.warrantyLevelId() != null) {
            builder.and(ws.warranty.warrantyLevel.id.eq(request.warrantyLevelId()));
        }

        if (request.durationInYears() != null) {
            builder.and(ws.warranty.durationInYears.eq(request.durationInYears()));
        }

        if (request.isMonthly() != null) {
            builder.and(ws.warranty.warrantyLevel.isMonthly.eq(request.isMonthly()));
        }

        if(request.isCorporate() != null) {
            builder.and(ws.warranty.isCorporate.eq(request.isCorporate()));
        }


        List<WarrantySale> sales = (List<WarrantySale>) warrantySaleRepository.findAll(builder);
        return warrantySaleRepository.findAllWithRelations(sales);
    }

    private boolean hasAuthority(String authority) {
        return currentUserService.getCurrentUser().getAuthorities().stream()
                .anyMatch(grantedAuthority -> authority.equals(grantedAuthority.getAuthority()));
    }
}
