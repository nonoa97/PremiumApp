package hu.norbi.mybeautifulpremium.service;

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

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    public List<Employee> findAll() {
        return  employeeRepository.findAllWithRelations();
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_STORE_ADMIN')")
    public List<Employee> findAllFromMyStore() {
        return findByStoreCode(currentUserService.getCurrentUserStoreCode());
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    public List<Employee> findByStoreCode(String storeCode) {
        return employeeRepository.findByStoreCode(storeCode);

    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    public Employee findByEmployeeCode(int employeeCode) {
        return employeeRepository.findByEmployeeCode(employeeCode).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found"));
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_STORE_ADMIN')")
    public Employee findByEmployeeCodeFromMyStore(int employeeCode) {
        return employeeRepository.findByEmployeeCodeAndStoreCode(employeeCode, currentUserService.getCurrentUserStoreCode()).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found")
        );
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_STORE_ADMIN')")
    public List<Employee> findByDepartmentFromMyStore(Department department) {
      return   employeeRepository.findByDepartmentAndStoreCode(department, currentUserService.getCurrentUserStoreCode());
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_STORE_ADMIN')")
    public List<Employee> findByPositionAndStoreCode(String position) {
      return   employeeRepository.findByPositionFromMyStore(position, currentUserService.getCurrentUserStoreCode());
    }


    @Transactional
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    public Employee updateEmployee(UpdateEmployeeRequest employeeDto){
        Employee existingEmployee = findByEmployeeCode(employeeDto.employeeCode());

        updateEmployee(employeeDto, existingEmployee);
        return existingEmployee;
    }

    @Transactional
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_STORE_ADMIN')")
    public Employee updateEmployeeFromMyStore(@Valid UpdateEmployeeRequest employeeDto) {
        Employee existingEmployee = findByEmployeeCode(employeeDto.employeeCode());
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
