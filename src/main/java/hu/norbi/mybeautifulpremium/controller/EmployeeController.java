package hu.norbi.mybeautifulpremium.controller;

import hu.norbi.mybeautifulpremium.dto.employee.EmployeeDto;
import hu.norbi.mybeautifulpremium.dto.employee.SearchEmployeeRequest;
import hu.norbi.mybeautifulpremium.dto.employee.UpdateEmployeeRequest;
import hu.norbi.mybeautifulpremium.mapper.employee.EmployeeMapper;
import hu.norbi.mybeautifulpremium.model.employee.Department;
import hu.norbi.mybeautifulpremium.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/employee")
public class EmployeeController {

    private final EmployeeService employeeService;
    private final EmployeeMapper employeeMapper;

    @GetMapping("/me")
    public EmployeeDto findCurrentEmployee() {
        return employeeMapper.employeeToEmployeeDto(employeeService.findCurrentEmployee());
    }

    @PostMapping("/search")
    public List<EmployeeDto> searchEmployee(@Valid @RequestBody SearchEmployeeRequest request) {
        return employeeMapper.employeeToEmployeeDtoList(employeeService.searchEmployee(request));
    }


    @PostMapping
    public EmployeeDto createEmployee(@Valid @RequestBody EmployeeDto employeeDto) {
        return  employeeMapper.employeeToEmployeeDto(
                employeeService.createEmployee(employeeMapper.employeeDtoToEmployee(employeeDto)));
    }

    @PostMapping("/create-store-admin")
    public EmployeeDto createStoreAdmin(@Valid @RequestBody EmployeeDto employeeDto) {
        return  employeeMapper.employeeToEmployeeDto(
                employeeService.createStoreAdmin(employeeMapper.employeeDtoToEmployee(employeeDto)));
    }

    @PutMapping
    public EmployeeDto updateEmployee(@Valid @RequestBody UpdateEmployeeRequest employeeDto) {
        return employeeMapper.employeeToEmployeeDto(
                employeeService.updateEmployee(employeeDto));
    }

    @PutMapping("/my-store")
    public EmployeeDto updateEmployeeFromMyStore(@Valid @RequestBody UpdateEmployeeRequest employeeDto) {
        return employeeMapper.employeeToEmployeeDto(
                employeeService.updateEmployeeFromMyStore(employeeDto));
    }









}
