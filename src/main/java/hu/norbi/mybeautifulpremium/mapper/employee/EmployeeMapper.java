package hu.norbi.mybeautifulpremium.mapper.employee;

import hu.norbi.mybeautifulpremium.dto.employee.EmployeeDto;
import hu.norbi.mybeautifulpremium.model.employee.Employee;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {

    EmployeeDto employeeToEmployeeDto(Employee employee);
    Employee employeeDtoToEmployee(EmployeeDto employeeDto);

    List<EmployeeDto> employeeToEmployeeDtoList(List<Employee> employees);
    List<Employee> employeeDtoToEmployeeList(List<EmployeeDto> employeeDtos);
}
