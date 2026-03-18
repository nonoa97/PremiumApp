package hu.norbi.mybeautifulpremium.dto.sale;

import hu.norbi.mybeautifulpremium.dto.employee.EmployeeDto;
import hu.norbi.mybeautifulpremium.dto.employee.StoreDto;
import hu.norbi.mybeautifulpremium.dto.warranty.WarrantyDto;

import java.time.LocalDate;

public record WarrantySaleDto(
        Long id,
        EmployeeDto employee,
        WarrantyDto warranty,
        StoreDto store,
        LocalDate date,
        int commissionAmount
) {
}
