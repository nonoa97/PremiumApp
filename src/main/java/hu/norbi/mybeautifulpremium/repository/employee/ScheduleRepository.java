package hu.norbi.mybeautifulpremium.repository.employee;

import hu.norbi.mybeautifulpremium.model.employee.Schedule;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ScheduleRepository extends
        JpaRepository<Schedule, Long>,
        QuerydslPredicateExecutor<Schedule> {

    @Query("SELECT s FROM Schedule s WHERE s.id = :id")
    @EntityGraph(attributePaths = {"employee", "employee.store", "scheduleType"})
    Optional<Schedule> findByIdWithRelations(@Param("id") long id);

    @Query("SELECT s FROM Schedule s WHERE s IN :schedules")
    @EntityGraph(attributePaths = {"employee", "scheduleType"})
    List<Schedule> findAllWithRelations(@Param("schedules") List<Schedule> schedules);
}
