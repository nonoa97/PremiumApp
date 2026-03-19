package hu.norbi.mybeautifulpremium.service;

import com.querydsl.core.BooleanBuilder;
import hu.norbi.mybeautifulpremium.dto.employee.SearchEmployeeRequest;
import hu.norbi.mybeautifulpremium.dto.employee.UpdateEmployeeRequest;
import hu.norbi.mybeautifulpremium.model.employee.*;
import hu.norbi.mybeautifulpremium.repository.employee.EmployeeRepository;
import hu.norbi.mybeautifulpremium.repository.employee.PositionRepository;
import hu.norbi.mybeautifulpremium.repository.employee.StoreRepository;
import hu.norbi.mybeautifulpremium.security.CurrentUserService;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final PositionRepository positionRepository;
    private final StoreRepository storeRepository;
    private final CurrentUserService currentUserService;
    private final PasswordEncoder passwordEncoder;

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_STORE_ADMIN')")
    public List<Employee> searchEmployee(SearchEmployeeRequest request) {
        QEmployee employee = QEmployee.employee;
        BooleanBuilder builder = new BooleanBuilder();

        if(currentUserService.hasAuthority("ROLE_STORE_ADMIN")){
            String currentStoreCode = currentUserService.getCurrentUserStoreCode();
            if (request.storeCode() != null && !currentStoreCode.equals(request.storeCode())) {
                throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You can only search in your own store");
            }

            if (request.employeeCode() != null) {
                if(!employeeRepository.existsByEmployeeCodeAndStore_StoreCode(request.employeeCode(), currentStoreCode)){
                    throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee Not Found");
                }

                builder.and(employee.employeeCode.eq(request.employeeCode()));
            }

            builder.and(employee.store.storeCode.eq(currentStoreCode));

        }else {
            if (request.employeeCode() != null) {
                builder.and(employee.employeeCode.eq(request.employeeCode()));
            }
           if (request.storeCode() != null) {
               builder.and(employee.store.storeCode.eq(request.storeCode()));
           }
        }

        if (request.firstName() != null) {
            builder.and(employee.firstName.eq(request.firstName()));
        }

        if (request.lastName() != null) {
            builder.and(employee.lastName.eq(request.lastName()));
        }

        if (request.positionId() != null) {
            builder.and(employee.position.id.eq(request.positionId()));
        }

        if (request.departments() != null) {
            builder.and(employee.departments.any().in(request.departments()));
        }

        List<Employee> employees = ( List<Employee>) employeeRepository.findAll(builder);
        return employeeRepository.findAllWithRelations(employees);
    }

    public Employee findCurrentEmployee() {
        return employeeRepository.findByEmployeeCode(currentUserService.getCurrentUserEmployeeCode()).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found")
        );
    }

    @Transactional
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_STORE_ADMIN')")
    public Employee createEmployee(Employee employee) {
        employee.getAuthorities().add(Authority.ROLE_EMPLOYEE);
        employee.setPassword(passwordEncoder.encode(
                employee.getLastName()+"_"+employee.getEmployeeCode()));
        return employeeRepository.save(employee);
    }

    @Transactional
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    public Employee createStoreAdmin(Employee employee) {
        employee.getAuthorities().add(Authority.ROLE_EMPLOYEE);
        employee.getAuthorities().add(Authority.ROLE_STORE_ADMIN);
        employee.setPassword(passwordEncoder.encode(
                employee.getLastName()+"_"+employee.getEmployeeCode()));
        return employeeRepository.save(employee);
    }




    @Transactional
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    public Employee updateEmployee(UpdateEmployeeRequest employeeDto){
        Employee existingEmployee = employeeRepository.findByEmployeeCode(employeeDto.employeeCode()).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee Not Found")
        );

        updateEmployee(employeeDto, existingEmployee);
        return existingEmployee;
    }

    @Transactional
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_STORE_ADMIN')")
    public Employee updateEmployeeFromMyStore(@Valid UpdateEmployeeRequest employeeDto) {
        Employee existingEmployee = employeeRepository.findByEmployeeCode(employeeDto.employeeCode()).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee Not Found")
        );
        if(!Objects.equals(existingEmployee.getStore().getStoreCode(), currentUserService.getCurrentUserStoreCode())){
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Employee not in your store");
        }

        if (employeeDto.storeId() != null){
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Updating store is not allowed");
        }

        updateEmployee(employeeDto, existingEmployee);
        return existingEmployee;
    }

    private void updateEmployee(UpdateEmployeeRequest employeeDto, Employee existingEmployee) {

        if(employeeDto.email() != null) {
            existingEmployee.setEmail(employeeDto.email());
        }
        if(employeeDto.firstName() != null) {
            existingEmployee.setFirstName(employeeDto.firstName());
        }
        if(employeeDto.lastName() != null) {
            existingEmployee.setLastName(employeeDto.lastName());
        }
        if(employeeDto.positionId() != null){
           Position position = positionRepository.findById(employeeDto.positionId()).orElseThrow(
                    () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Position not Found")
            );
           existingEmployee.setPosition(position);
        }
        if(employeeDto.storeId() != null){

            Store store = storeRepository.findById(employeeDto.storeId()).orElseThrow(
                    () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Store not found")
            );
            existingEmployee.setStore(store);

        }
        if(employeeDto.departments() != null){
            existingEmployee.setDepartments(employeeDto.departments());
        }
    }

}
