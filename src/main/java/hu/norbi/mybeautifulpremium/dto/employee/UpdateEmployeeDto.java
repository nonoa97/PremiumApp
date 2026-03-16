package hu.norbi.mybeautifulpremium.dto.employee;

import hu.norbi.mybeautifulpremium.model.employee.Department;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.util.Set;

public record UpdateEmployeeDto(

        @Positive
        @NotNull
        int employeeCode,
        @Email
        String email,
        String firstName,
        String lastName,
        Long storeId,
        Long positionId,
        Set<Department> departments)
         {
}
