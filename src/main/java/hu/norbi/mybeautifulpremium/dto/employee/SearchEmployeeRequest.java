package hu.norbi.mybeautifulpremium.dto.employee;

import hu.norbi.mybeautifulpremium.model.employee.Department;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.Set;

public record SearchEmployeeRequest(

        Integer employeeCode,
        String firstName,
        String lastName,
        String storeCode,
        Long positionId,
        Set<Department> departments)
         {
}
