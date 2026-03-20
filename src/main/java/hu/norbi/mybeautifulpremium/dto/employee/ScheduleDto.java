package hu.norbi.mybeautifulpremium.dto.employee;

import hu.norbi.mybeautifulpremium.model.employee.ScheduleType;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalTime;

public record ScheduleDto(

         @NotNull
         Long id,
         LocalDate date,
         LocalTime startTime,
         LocalTime endTime,
         ScheduleType scheduleType,
         String note
) {
}
