package hu.norbi.mybeautifulpremium.controller;

import hu.norbi.mybeautifulpremium.dto.employee.EmployeeDto;
import hu.norbi.mybeautifulpremium.dto.employee.UpdateEmployeeRequest;
import hu.norbi.mybeautifulpremium.mapper.employee.EmployeeMapper;
import hu.norbi.mybeautifulpremium.model.employee.Department;
import hu.norbi.mybeautifulpremium.model.employee.Employee;
import hu.norbi.mybeautifulpremium.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/employee")
public class EmployeeController {

    private final EmployeeService employeeService;
    private final EmployeeMapper employeeMapper;
    private final PasswordEncoder passwordEncoder;

    @GetMapping("/jelszo")
    public String test(){
        Employee employee1 = employeeService.findByEmployeeCode(12454);
        Employee employee2 = employeeService.findByEmployeeCode(10631);
        Employee employee3 = employeeService.findByEmployeeCode(12345);
        String jelszo1 = passwordEncoder.encode("N1o9r9b7i");
        String jelszo2 = passwordEncoder.encode("user1");
        String jelszo3 = passwordEncoder.encode("admin1");
        employee1.setPassword(jelszo1);
        employee2.setPassword(jelszo2);
        employee3.setPassword(jelszo3);

        return "N1o9r9b7i "+jelszo1+" user1 "+jelszo2+" admin1 "+jelszo3;

    }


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
    public EmployeeDto updateEmployee(@Valid @RequestBody UpdateEmployeeRequest employeeDto) {
        return employeeMapper.employeeToEmployeeDto(
                employeeService.updateEmployee(employeeDto));
    }

    @PutMapping("/my-store")
    public EmployeeDto updateEmployeeFromMyStore(@Valid @RequestBody UpdateEmployeeRequest employeeDto) {
        return employeeMapper.employeeToEmployeeDto(
                employeeService.updateEmployeeFromMyStore(employeeDto));
    }

    @GetMapping("/{storeCode}")
    public List<EmployeeDto> findByStoreCode(@PathVariable String storeCode) {
        return employeeMapper.employeeToEmployeeDtoList(employeeService.findByStoreCode(storeCode));
    }

    @GetMapping("/my-store")
    public List<EmployeeDto> findAllFromMyStore() {
        return employeeMapper.employeeToEmployeeDtoList(employeeService.findAllFromMyStore());
    }

    @GetMapping("/find/{employeeCode}")
    public EmployeeDto findByEmployeeCode(@PathVariable int employeeCode) {
        return employeeMapper.employeeToEmployeeDto(employeeService.findByEmployeeCode(employeeCode));
    }

    @GetMapping("/my-store/find/{employeeCode}")
    public EmployeeDto findByEmployeeCodeFromMyStore(@PathVariable int employeeCode) {
        return employeeMapper.employeeToEmployeeDto(employeeService.findByEmployeeCodeFromMyStore(employeeCode));
    }

    @GetMapping("/my-store/department")
    public List<EmployeeDto> findByDepartmentFromMyStore(@RequestParam Department department) {
        return employeeMapper.employeeToEmployeeDtoList(employeeService.findByDepartmentFromMyStore(department));
    }

    @GetMapping("/my-store/{position}")
    public List<EmployeeDto> findByPositionFromMyStore(@PathVariable String position) {

        return employeeMapper.employeeToEmployeeDtoList(employeeService.findByPositionAndStoreCode(position));
    }






}
