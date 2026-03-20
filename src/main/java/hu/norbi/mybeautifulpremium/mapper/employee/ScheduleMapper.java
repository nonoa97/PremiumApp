package hu.norbi.mybeautifulpremium.mapper.employee;

import hu.norbi.mybeautifulpremium.dto.employee.ScheduleDto;
import hu.norbi.mybeautifulpremium.model.employee.Schedule;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ScheduleMapper {

    Schedule scheduleDtoToSchedule(ScheduleDto scheduleDto);
    ScheduleDto scheduleToScheduleDto(Schedule schedule);

    List<ScheduleDto> schedulesToScheduleDto(List<Schedule> schedules);
    List<Schedule> schedulesToSchedule(List<ScheduleDto> scheduleDtos);
}
