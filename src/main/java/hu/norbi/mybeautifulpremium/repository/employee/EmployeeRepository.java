package hu.norbi.mybeautifulpremium.repository.employee;
import hu.norbi.mybeautifulpremium.model.employee.Department;
import hu.norbi.mybeautifulpremium.model.employee.Employee;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;


public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

    @Query("SELECT e FROM Employee e")
    @EntityGraph(attributePaths = {"store", "position", "departments"})
    List<Employee> findAllWithRelations();

    @Query("SELECT e FROM Employee e WHERE e.store.storeCode = :storeCode ")
    @EntityGraph(attributePaths = {"store", "position", "departments"})
    List<Employee> findByStoreCode(@Param("storeCode") String storeCode);

    @Query("SELECT e FROM Employee e WHERE e.employeeCode = :employeeCode ")
    @EntityGraph(attributePaths = {"store", "position", "departments", "authorities"})
    Optional<Employee> findByEmployeeCode(@Param("employeeCode") int employeeCode);

    @Query("SELECT e FROM Employee e WHERE e.employeeCode = :employeeCode  and e.store.storeCode = :storeCode")
    @EntityGraph(attributePaths = {"store", "position", "departments"})
    Optional<Employee> findByEmployeeCodeAndStoreCode(@Param("employeeCode") int employeeCode, @Param("storeCode") String storeCode);

    @Query("SELECT e FROM Employee e WHERE :department MEMBER OF e.departments and e.store.storeCode = :storeCode")
    @EntityGraph(attributePaths = {"store", "position", "departments"})
    List<Employee> findByDepartmentAndStoreCode(@Param("department") Department department, @Param("storeCode") String storeCode);

    @Query("SELECT e FROM Employee e WHERE e.position.positionName = :position and e.store.storeCode = :storeCode")
    @EntityGraph(attributePaths = {"store", "position", "departments"})
    List<Employee> findByPositionFromMyStore(@Param("position") String position, @Param("storeCode") String storeCode);
}
