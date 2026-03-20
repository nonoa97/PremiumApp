package hu.norbi.mybeautifulpremium.service;

import com.querydsl.core.BooleanBuilder;
import hu.norbi.mybeautifulpremium.dto.sale.WarrantySaleSearchRequest;
import hu.norbi.mybeautifulpremium.model.employee.Employee;
import hu.norbi.mybeautifulpremium.model.sale.QWarrantySale;
import hu.norbi.mybeautifulpremium.model.sale.WarrantySale;
import hu.norbi.mybeautifulpremium.model.warranty.Warranty;
import hu.norbi.mybeautifulpremium.repository.employee.EmployeeRepository;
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
    private final EmployeeRepository employeeRepository;

    @Transactional
    public WarrantySale createWarrantySale(WarrantySale warrantySale) {
        Warranty warranty = warrantyService.findById(warrantySale.getWarranty().getId());
        Employee employee = employeeRepository.findByEmployeeCode(currentUserService.getCurrentUserEmployeeCode()).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee Not Found")
        );
        if (warrantySale.getDate() == null) {
            warrantySale.setDate(LocalDate.now());
        }
        warrantySale.setWarranty(warranty);
        warrantySale.setEmployee(employee);
        warrantySale.setStore(employee.getStore());
        warrantySale.setCommissionAmount(warranty.getMultiplier() * warranty.getPrice());

        return warrantySaleRepository.save(warrantySale);
    }

    public void deleteCurrentUsersWarrantySale(long id) {
        WarrantySale warrantySale = warrantySaleRepository.findByIdWithEmployee(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "WarrantySale with id " + id + " not found"));

        if(warrantySale.getEmployee().getEmployeeCode() == currentUserService.getCurrentUserEmployeeCode()) {
            warrantySaleRepository.delete(warrantySale);
        }else{
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You are not allowed to delete this WarrantySale");
        }
    }

    public List<WarrantySale> searchWarrantySales(WarrantySaleSearchRequest request) {
        QWarrantySale sale = QWarrantySale.warrantySale;
        BooleanBuilder builder = new BooleanBuilder();

        if (currentUserService.hasAuthority("ROLE_ADMIN")) {
            if (request.storeCode() != null) {
                builder.and(sale.store.storeCode.eq(request.storeCode()));
            }
            if (request.employeeCode() != null) {
                builder.and(sale.employee.employeeCode.eq(request.employeeCode()));
            }
        }else if (currentUserService.hasAuthority("ROLE_STORE_ADMIN")) {
            String currentStoreCode = currentUserService.getCurrentUserStoreCode();

            if (request.storeCode() != null && !currentStoreCode.equals(request.storeCode())) {
                throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You can only search in your own store");
            }

            if (request.employeeCode() != null) {
               if(!employeeRepository.existsByEmployeeCodeAndStore_StoreCode(request.employeeCode(), currentStoreCode)){
                   throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee Not Found");
               }

                builder.and(sale.employee.employeeCode.eq(request.employeeCode()));
            }

            builder.and(sale.store.storeCode.eq(currentStoreCode));
        }else {
            if (request.storeCode() != null &&
                    !currentUserService.getCurrentUserStoreCode().equals(request.storeCode())) {
                throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You can only search your own warranty sales");
            }

            if ((request.employeeCode() != null) &&
                    (currentUserService.getCurrentUserEmployeeCode() != request.employeeCode())) {
                throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You can only search your own warranty sales");
            }
            builder.and(sale.store.storeCode.eq(currentUserService.getCurrentUserStoreCode()));
            builder.and(sale.employee.employeeCode.eq(currentUserService.getCurrentUserEmployeeCode()));
        }

        if (request.fromDate() != null) {
            LocalDate toDate = request.toDate() != null ? request.toDate() : request.fromDate();
            builder.and(sale.date.between(request.fromDate(), toDate));
        }

        if (request.warrantyId() != null) {
            builder.and(sale.warranty.id.eq(request.warrantyId()));
        }

        if (request.warrantyTypeId() != null) {
            builder.and(sale.warranty.warrantyType.id.eq(request.warrantyTypeId()));
        }

        if (request.warrantyLevelId() != null) {
            builder.and(sale.warranty.warrantyLevel.id.eq(request.warrantyLevelId()));
        }

        if (request.durationInYears() != null) {
            builder.and(sale.warranty.durationInYears.eq(request.durationInYears()));
        }

        if (request.isMonthly() != null) {
            builder.and(sale.warranty.warrantyLevel.isMonthly.eq(request.isMonthly()));
        }

        if(request.isCorporate() != null) {
            builder.and(sale.warranty.isCorporate.eq(request.isCorporate()));
        }


        List<WarrantySale> sales = (List<WarrantySale>) warrantySaleRepository.findAll(builder);
        return warrantySaleRepository.findAllWithRelations(sales);
    }


}
