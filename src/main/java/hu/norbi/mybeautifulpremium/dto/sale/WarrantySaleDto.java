package hu.norbi.mybeautifulpremium.dto.sale;

import hu.norbi.mybeautifulpremium.dto.employee.EmployeeDto;
import hu.norbi.mybeautifulpremium.dto.employee.StoreDto;
import hu.norbi.mybeautifulpremium.dto.warranty.WarrantyDto;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record WarrantySaleDto(
        Long id,
        EmployeeDto employee,
        @NotNull
        WarrantyDto warranty,
        StoreDto store,
        LocalDate date,
        int commissionAmount
) {
}
