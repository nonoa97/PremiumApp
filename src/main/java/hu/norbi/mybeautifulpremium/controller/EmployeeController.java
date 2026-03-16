package hu.norbi.mybeautifulpremium.controller;

import hu.norbi.mybeautifulpremium.dto.employee.EmployeeDto;
import hu.norbi.mybeautifulpremium.dto.employee.UpdateEmployeeDto;
import hu.norbi.mybeautifulpremium.mapper.employee.EmployeeMapper;
import hu.norbi.mybeautifulpremium.model.employee.Department;
import hu.norbi.mybeautifulpremium.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/employee")
public class EmployeeController {

    private final EmployeeService employeeService;
    private final EmployeeMapper employeeMapper;
    private String currentStoreCode = "H023";


    @GetMapping
    public List<EmployeeDto> getAllEmployees() {
        return employeeMapper.employeeToEmployeeDtoList(employeeService.findAll());
    }

    @PostMapping
    public EmployeeDto createEmployee(@Valid @RequestBody EmployeeDto employeeDto) {
        return  employeeMapper.employeeToEmployeeDto(
                employeeService.createEmployee(employeeMapper.employeeDtoToEmployee(employeeDto)));
    }

    @PutMapping
    public EmployeeDto updateEmployee(@Valid @RequestBody UpdateEmployeeDto employeeDto) {
        return employeeMapper.employeeToEmployeeDto(
                employeeService.updateEmployee(employeeDto));
    }

    @PutMapping("/my-store")
    public EmployeeDto updateEmployeeFromMyStore(@Valid @RequestBody UpdateEmployeeDto employeeDto) {
        return employeeMapper.employeeToEmployeeDto(
                employeeService.updateEmployeeFromMyStore(employeeDto, currentStoreCode));
    }

    @GetMapping("/{storeCode}")
    public List<EmployeeDto> findByStoreCode(@PathVariable String storeCode) {
        return employeeMapper.employeeToEmployeeDtoList(employeeService.findByStoreCode(storeCode));
    }

    @GetMapping("/my-store")
    public List<EmployeeDto> findAllFromMyStore() {
        return employeeMapper.employeeToEmployeeDtoList(employeeService.findByStoreCode(currentStoreCode));
    }

    @GetMapping("/find/{employeeCode}")
    public EmployeeDto findByEmployeeCode(@PathVariable int employeeCode) {
        return employeeMapper.employeeToEmployeeDto(employeeService.findByEmployeeCode(employeeCode));
    }

    @GetMapping("/my-store/find/{employeeCode}")
    public EmployeeDto findByEmployeeCodeFromMyStore(@PathVariable int employeeCode) {
        // storeCode kell még
        return employeeMapper.employeeToEmployeeDto(employeeService.findByEmployeeCodeAndStoreCode(employeeCode, currentStoreCode));
    }

    @GetMapping("/my-store/department")
    public List<EmployeeDto> findByDepartmentFromMyStore(@RequestParam Department department) {
        // storeCode kell még
        return employeeMapper.employeeToEmployeeDtoList(employeeService.findByDepartmentAndStoreCode(department, currentStoreCode));
    }

    @GetMapping("/my-store/{position}")
    public List<EmployeeDto> findByPositionFromMyStore(@PathVariable String position) {

        return employeeMapper.employeeToEmployeeDtoList(employeeService.findByPositionAndStoreCode(position, currentStoreCode));
    }






}
