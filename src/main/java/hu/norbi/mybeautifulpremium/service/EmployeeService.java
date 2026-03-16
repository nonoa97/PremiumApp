package hu.norbi.mybeautifulpremium.service;

import hu.norbi.mybeautifulpremium.dto.employee.UpdateEmployeeDto;
import hu.norbi.mybeautifulpremium.model.employee.*;
import hu.norbi.mybeautifulpremium.repository.employee.EmployeeRepository;
import hu.norbi.mybeautifulpremium.repository.employee.PositionRepository;
import hu.norbi.mybeautifulpremium.repository.employee.StoreRepository;
import hu.norbi.mybeautifulpremium.security.UserInfo;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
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
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public Employee createEmployee(Employee employee) {
        employee.getAuthorities().add(Authority.ROLE_EMPLOYEE);
        employee.setPassword(passwordEncoder.encode(
                employee.getLastName()+"_"+employee.getEmployeeCode()));
        return employeeRepository.save(employee);
    }

    @Transactional
    public Employee createStoreAdmin(Employee employee) {
        employee.getAuthorities().add(Authority.ROLE_EMPLOYEE);
        employee.getAuthorities().add(Authority.ROLE_STORE_ADMIN);
        employee.setPassword(passwordEncoder.encode(
                employee.getLastName()+"_"+employee.getEmployeeCode()));
        return employeeRepository.save(employee);
    }

    public List<Employee> findAll() {
        return  employeeRepository.findAllEmployee();
    }

    public List<Employee> findAllFromMyStore() {
        return findByStoreCode(getCurrentUsersStoreCode());
    }

    public List<Employee> findByStoreCode(String storeCode) {
        return employeeRepository.findByStoreCode(storeCode);

    }

    public Employee findByEmployeeCode(int employeeCode) {
        return employeeRepository.findByEmployeeCode(employeeCode).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found"));
    }

    public Employee findByEmployeeCodeFromMyStore(int employeeCode) {
        return employeeRepository.findByEmployeeCodeAndStoreCode(employeeCode, getCurrentUsersStoreCode()).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found")
        );
    }

    public List<Employee> findByDepartmentFromMyStore(Department department) {
      return   employeeRepository.findByDepartmentAndStoreCode(department, getCurrentUsersStoreCode());
    }

    public List<Employee> findByPositionAndStoreCode(String position) {
      return   employeeRepository.findByPositionAndStoreCode(position, getCurrentUsersStoreCode());
    }


    @Transactional
    public Employee updateEmployee(UpdateEmployeeDto employeeDto){
        Employee existingEmployee = findByEmployeeCode(employeeDto.employeeCode());

        updateEmployee(employeeDto, existingEmployee);
        return existingEmployee;
    }

    @Transactional
    public Employee updateEmployeeFromMyStore(@Valid UpdateEmployeeDto employeeDto) {
        Employee existingEmployee = findByEmployeeCode(employeeDto.employeeCode());
        if(!Objects.equals(existingEmployee.getStore().getStoreCode(), getCurrentUsersStoreCode())){
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Employee not in your store");
        }

        if (employeeDto.storeId() != null){
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Updating store is not allowed");
        }

        updateEmployee(employeeDto, existingEmployee);
        return existingEmployee;
    }

    private void updateEmployee(UpdateEmployeeDto employeeDto, Employee existingEmployee) {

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

    private String getCurrentUsersStoreCode() {
        UserInfo userInfo = (UserInfo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return userInfo.getStoreCode();
    }


}
