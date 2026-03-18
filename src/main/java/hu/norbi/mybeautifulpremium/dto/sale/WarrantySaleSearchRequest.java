package hu.norbi.mybeautifulpremium.dto.sale;

import jakarta.validation.constraints.AssertTrue;
import java.time.LocalDate;

public record WarrantySaleSearchRequest(
        LocalDate fromDate,
        LocalDate toDate,
        Long warrantyId,
        String storeCode,
        Integer employeeCode
) {

    @AssertTrue(message = "fromDate cannot be later than toDate")
    public boolean isDateRangeOrderValid() {
        if (fromDate == null || toDate == null) {
            return true;
        }
        return !fromDate.isAfter(toDate);
    }
}

