package hu.norbi.mybeautifulpremium.dto.sale;

import jakarta.validation.constraints.AssertTrue;
import java.time.LocalDate;

public record WarrantySaleSearchRequest(
        LocalDate fromDate,
        LocalDate toDate,
        String storeCode,
        Integer employeeCode,

        Long warrantyId,
        Long warrantyTypeId,
        Long warrantyLevelId,
        Integer durationInYears,
        Boolean isMonthly,
        Boolean isCorporate
) {

    @AssertTrue(message = "toDate can only be provided together with fromDate")
    public boolean isToDateUsageValid() {
        return toDate == null || fromDate != null;
    }

    @AssertTrue(message = "fromDate cannot be later than toDate")
    public boolean isDateRangeOrderValid() {
        if (fromDate == null || toDate == null) {
            return true;
        }
        return !fromDate.isAfter(toDate);
    }

}

