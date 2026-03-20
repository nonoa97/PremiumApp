package hu.norbi.mybeautifulpremium.dto.employee;

import java.util.List;

public record EmployeeScheduleDto(
        EmployeeDto employee,
        List<ScheduleDto> schedules
) {
}
