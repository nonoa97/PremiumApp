package hu.norbi.mybeautifulpremium.service;

import hu.norbi.mybeautifulpremium.dto.employee.UpdateEmployeeDto;
import hu.norbi.mybeautifulpremium.model.employee.Department;
import hu.norbi.mybeautifulpremium.model.employee.Employee;
import hu.norbi.mybeautifulpremium.model.employee.Position;
import hu.norbi.mybeautifulpremium.model.employee.Store;
import hu.norbi.mybeautifulpremium.repository.employee.EmployeeRepository;
import hu.norbi.mybeautifulpremium.repository.employee.PositionRepository;
import hu.norbi.mybeautifulpremium.repository.employee.StoreRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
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

    @Transactional
    public Employee createEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    public List<Employee> findAll() {
        return  employeeRepository.findAllEmployee();
    }

    public List<Employee> findByStoreCode(String storeCode) {
        return employeeRepository.findByStoreCode(storeCode);

    }

    public Employee findByEmployeeCode(int employeeCode) {
        return employeeRepository.findByEmployeeCode(employeeCode).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found"));
    }

    public Employee findByEmployeeCodeAndStoreCode(int employeeCode, String currentStoreCode) {
        return employeeRepository.findByEmployeeCodeAndStoreCode(employeeCode, currentStoreCode).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found")
        );
    }

    public List<Employee> findByDepartmentAndStoreCode(Department department, String currentStoreCode) {
      return   employeeRepository.findByDepartmentAndStoreCode(department, currentStoreCode);
    }

    public List<Employee> findByPositionAndStoreCode(String position, String currentStoreCode) {
      return   employeeRepository.findByPositionAndStoreCode(position, currentStoreCode);
    }


    @Transactional
    public Employee updateEmployee(UpdateEmployeeDto employeeDto){
        Employee existingEmployee = findByEmployeeCode(employeeDto.employeeCode());

        updateEmployee(employeeDto, existingEmployee);
        return existingEmployee;
    }

    @Transactional
    public Employee updateEmployeeFromMyStore(@Valid UpdateEmployeeDto employeeDto, String currentStoreCode) {
        Employee existingEmployee = findByEmployeeCode(employeeDto.employeeCode());
        if(!Objects.equals(existingEmployee.getStore().getStoreCode(), currentStoreCode)){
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


}
