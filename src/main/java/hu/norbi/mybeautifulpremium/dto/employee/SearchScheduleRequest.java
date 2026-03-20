package hu.norbi.mybeautifulpremium.dto.employee;

import hu.norbi.mybeautifulpremium.model.employee.Department;
import jakarta.validation.constraints.AssertTrue;

import java.time.LocalDate;
import java.util.Set;

public record SearchScheduleRequest(
        Integer employeeCode,
        String storeCode,
        Long positionId,
        Set<Department> departments,
        LocalDate fromDate,
        LocalDate toDate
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
