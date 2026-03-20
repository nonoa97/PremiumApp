package hu.norbi.mybeautifulpremium.service;

import com.querydsl.core.BooleanBuilder;
import hu.norbi.mybeautifulpremium.dto.employee.EmployeeScheduleDto;
import hu.norbi.mybeautifulpremium.dto.employee.ScheduleDto;
import hu.norbi.mybeautifulpremium.dto.employee.SearchScheduleRequest;
import hu.norbi.mybeautifulpremium.mapper.employee.EmployeeMapper;
import hu.norbi.mybeautifulpremium.mapper.employee.ScheduleMapper;
import hu.norbi.mybeautifulpremium.model.employee.*;
import hu.norbi.mybeautifulpremium.repository.employee.EmployeeRepository;
import hu.norbi.mybeautifulpremium.repository.employee.ScheduleRepository;
import hu.norbi.mybeautifulpremium.security.CurrentUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ScheduleService {

    private final ScheduleRepository scheduleRepository;
    private final CurrentUserService  currentUserService;
    private final EmployeeRepository employeeRepository;
    private final ScheduleMapper  scheduleMapper;
    private final EmployeeMapper employeeMapper;

    @Transactional(readOnly = true)
    public List<EmployeeScheduleDto> searchSchedule(SearchScheduleRequest request) {
        QSchedule schedule = QSchedule.schedule;
        BooleanBuilder builder = new BooleanBuilder();
        String currentStoreCode = currentUserService.getCurrentUserStoreCode();
        int currentEmployeeCode = currentUserService.getCurrentUserEmployeeCode();

        if(currentUserService.hasAuthority("ROLE_ADMIN")){
            if (request.storeCode() != null) {
                builder.and(schedule.employee.store.storeCode.eq(request.storeCode()));
            }

            if (request.employeeCode() != null) {
                builder.and(schedule.employee.employeeCode.eq(request.employeeCode()));
            }
        }else if (currentUserService.hasAuthority("ROLE_STORE_ADMIN")) {


            if (request.storeCode() != null && !currentStoreCode.equals(request.storeCode())) {
                throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You can only search in your own store");
            }

            if (request.employeeCode() != null) {
                if(!employeeRepository.existsByEmployeeCodeAndStore_StoreCode(request.employeeCode(), currentStoreCode)){
                    throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee Not Found");
                }
                builder.and(schedule.employee.employeeCode.eq(request.employeeCode()));
        }
            builder.and(schedule.employee.store.storeCode.eq(currentStoreCode));
    }else{
            if (request.storeCode() != null &&
                    !currentStoreCode.equals(request.storeCode())) {
                throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You can only search your schedule");
            }

            if ((request.employeeCode() != null) &&
                    (currentEmployeeCode != request.employeeCode())) {
                throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You can only search your schedule");
            }
            builder.and(schedule.employee.employeeCode.eq(currentEmployeeCode));
            builder.and(schedule.employee.store.storeCode.eq(currentStoreCode));
        }

        if (request.positionId() != null) {
            builder.and(schedule.employee.position.id.eq(request.positionId()));

        }

        if (request.departments() != null) {
            builder.and(schedule.employee.departments.any().in(request.departments()));
        }

        if (request.fromDate() != null) {
            LocalDate toDate = request.toDate() != null ? request.toDate() : request.fromDate();

            builder.and(schedule.date.goe(request.fromDate()));
            builder.and(schedule.date.loe(toDate));
        }


        List<Schedule> schedules = (List<Schedule>) scheduleRepository.findAll(builder);
        schedules = scheduleRepository.findAllWithRelations(schedules);

        return mapToEmployeeScheduleResponses(schedules);
        }


    @Transactional(readOnly = true)
    public List<EmployeeScheduleDto> findCoworkerSchedulesForCurrentUser() {
         QSchedule schedule = QSchedule.schedule;
         BooleanBuilder builder = new BooleanBuilder();

         String currentStoreCode = currentUserService.getCurrentUserStoreCode();
         int currentEmployeeCode = currentUserService.getCurrentUserEmployeeCode();
         LocalDate fromDate = LocalDate.now().withDayOfMonth(1);
         LocalDate toDate = fromDate.withDayOfMonth(fromDate.lengthOfMonth());
         Employee currentUser = employeeRepository.findByEmployeeCode(currentEmployeeCode).orElseThrow(
               () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee Not Found")
         );
         Set<Department> departments = currentUser.getDepartments();
         long positionId = currentUser.getPosition().getId();

        builder.and(schedule.employee.employeeCode.ne(currentEmployeeCode));
         builder.and(schedule.employee.store.storeCode.eq(currentStoreCode));
         builder.and(schedule.date.goe(fromDate));
         builder.and(schedule.date.loe(toDate));

        // Position id 1 represents cashier
         if (positionId == 1){
             builder.and(schedule.employee.position.id.eq(positionId));
         }else {
             builder.and(schedule.employee.departments.any().in(departments));
         }
        List<Schedule> schedules = (List<Schedule>) scheduleRepository.findAll(builder);
        schedules = scheduleRepository.findAllWithRelations(schedules);

        return mapToEmployeeScheduleResponses(schedules);
        }

    private List<EmployeeScheduleDto> mapToEmployeeScheduleResponses(List<Schedule> schedules) {
        Map<Employee, List<Schedule>> schedulesByEmployee = schedules.stream()
                .collect(Collectors.groupingBy(Schedule::getEmployee));

        return schedulesByEmployee.entrySet().stream()
                .map(entry -> new EmployeeScheduleDto(
                        employeeMapper.employeeToEmployeeDto(entry.getKey()),
                        scheduleMapper.schedulesToScheduleDto(entry.getValue())
                ))
                .toList();
    }

    @Transactional
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_STORE_ADMIN')")
    public EmployeeScheduleDto createScheduleForEmployee(EmployeeScheduleDto schedule) {
        Employee employee = employeeRepository.findByEmployeeCode(schedule.employee().employeeCode()).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee Not Found")
        );
        if (!currentUserService.hasAuthority("ROLE_ADMIN")) {
            if(!employee.getStore().getStoreCode().equals(currentUserService.getCurrentUserStoreCode())){
                throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You can only create schedule for your store");
            }
        }

        List<Schedule> schedules = schedule.schedules().stream().map(
                scheduleMapper::scheduleDtoToSchedule).peek(
                        s -> s.setEmployee(employee)
        ).toList();
       List<Schedule> response = scheduleRepository.saveAll(schedules);
       return mapToEmployeeScheduleResponses(response).get(0);
    }

    @Transactional
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_STORE_ADMIN')")
    public List<EmployeeScheduleDto> createScheduleForEmployees(List<EmployeeScheduleDto> employeeSchedules) {
        return employeeSchedules.stream()
                .map(this::createScheduleForEmployee)
                .toList();
    }

    @Transactional
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_STORE_ADMIN')")
    public EmployeeScheduleDto updateEmployeeScheduleDay(ScheduleDto dto) {
        Schedule schedule = scheduleRepository.findByIdWithRelations(dto.id()).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Schedule Not Found")
        );
        List<Schedule> list = new ArrayList<>();
        list.add(updateSchedule(schedule, dto));
       return mapToEmployeeScheduleResponses(list).get(0);

    }

    @Transactional
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_STORE_ADMIN')")
    public EmployeeScheduleDto updateEmployeeScheduleDays(List<ScheduleDto> schedules) {
        Map<Long, Schedule> schedulesById = schedules.stream()
                .collect(Collectors.toMap(
                        ScheduleDto::id,
                        scheduleDto -> scheduleRepository.findByIdWithRelations(scheduleDto.id()).orElseThrow(
                                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Schedule Not Found")
                        )
                ));
        Set<Integer> employeeCodes = schedulesById.values().stream()
                .map(schedule -> schedule.getEmployee().getEmployeeCode())
                .collect(Collectors.toSet());

        if (employeeCodes.size() != 1) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Schedules must belong to exactly one employee");
        }

        List<Schedule> updatedSchedules = schedules.stream()
                .map(scheduleDto -> updateSchedule(
                        schedulesById.get(scheduleDto.id()),
                        scheduleDto
                ))
                .toList();

        List<Schedule> savedSchedules = scheduleRepository.saveAll(updatedSchedules);
        return  mapToEmployeeScheduleResponses(savedSchedules).get(0);



    }

    private Schedule updateSchedule(Schedule schedule, ScheduleDto dto) {

        if (!currentUserService.hasAuthority("ROLE_ADMIN")) {
            if(!schedule.getEmployee().getStore().getStoreCode().equals(currentUserService.getCurrentUserStoreCode())){
                throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You can only update schedule for your store");
            }
        }

        if (dto.startTime() != null) {
            schedule.setStartTime(dto.startTime());
        }
        if (dto.endTime() != null) {
            schedule.setEndTime(dto.endTime());
        }

        if (dto.note() != null) {
            schedule.setNote(dto.note());
        }

        if(dto.scheduleType() != null){
            schedule.setScheduleType(dto.scheduleType());
            if (dto.scheduleType() != ScheduleType.WORK_DAY) {
                schedule.setStartTime(null);
                schedule.setEndTime(null);
            }
        }
        return schedule;

    }


}
