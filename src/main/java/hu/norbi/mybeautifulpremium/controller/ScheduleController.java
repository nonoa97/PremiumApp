package hu.norbi.mybeautifulpremium.controller;

import hu.norbi.mybeautifulpremium.dto.employee.EmployeeScheduleDto;
import hu.norbi.mybeautifulpremium.dto.employee.ScheduleDto;
import hu.norbi.mybeautifulpremium.dto.employee.SearchScheduleRequest;
import hu.norbi.mybeautifulpremium.mapper.employee.ScheduleMapper;
import hu.norbi.mybeautifulpremium.service.ScheduleService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/schedule")
public class ScheduleController {

    private final ScheduleService scheduleService;
    private final ScheduleMapper scheduleMapper;

    @PostMapping("/search")
    public List<EmployeeScheduleDto> searchSchedule(@RequestBody SearchScheduleRequest request){
            return scheduleService.searchSchedule(request);
    }

    @GetMapping("/coworkers")
    public List<EmployeeScheduleDto> findCoworkerSchedulesForCurrentUser(){
        return  scheduleService.findCoworkerSchedulesForCurrentUser();
    }

    @PostMapping
    public EmployeeScheduleDto createScheduleForEmployee(@RequestBody EmployeeScheduleDto schedule){
        return scheduleService.createScheduleForEmployee(schedule);
    }

    @PostMapping("/employees")
    public List<EmployeeScheduleDto> createScheduleForEmployees(@RequestBody List<EmployeeScheduleDto> employeeSchedules) {
        return scheduleService.createScheduleForEmployees(employeeSchedules);
    }

    @PutMapping("/day")
    public EmployeeScheduleDto updateEmployeeScheduleDay(@RequestBody ScheduleDto schedule){
        return scheduleService.updateEmployeeScheduleDay(schedule);
    }

    @PutMapping("/days")
    public EmployeeScheduleDto updateEmployeeScheduleDays(@RequestBody List<ScheduleDto> schedules){
        return scheduleService.updateEmployeeScheduleDays(schedules);
    }
}
