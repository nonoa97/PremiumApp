package hu.norbi.mybeautifulpremium.dto.employee;

import hu.norbi.mybeautifulpremium.model.employee.Department;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.Set;


public record EmployeeDto(
        @Positive
        int employeeCode,
        @NotBlank
        @Email
        String email,
        @NotBlank
        String firstName,
        @NotBlank
        String lastName,
        @NotNull
        StoreDto store,
        @NotNull
        PositionDto position,
        @NotBlank
        Set<Department> departments) {
}
