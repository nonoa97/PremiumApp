package hu.norbi.mybeautifulpremium.repository.employee;
import hu.norbi.mybeautifulpremium.model.employee.Employee;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;


public interface EmployeeRepository extends
        JpaRepository<Employee, Integer>,
        QuerydslPredicateExecutor<Employee>
         {

    @Query("SELECT e FROM Employee e WHERE e IN :employees")
    @EntityGraph(attributePaths = {"store", "position", "departments"})
    List<Employee> findAllWithRelations(@Param("employees") List<Employee> employees);


    @Query("SELECT e FROM Employee e WHERE e.employeeCode = :employeeCode ")
    @EntityGraph(attributePaths = {"store", "position", "departments", "authorities"})
    Optional<Employee> findByEmployeeCode(@Param("employeeCode") int employeeCode);

    @Query("SELECT e FROM Employee e WHERE e.employeeCode = :employeeCode  and e.store.storeCode = :storeCode")
    @EntityGraph(attributePaths = {"store", "position", "departments"})
    Optional<Employee> findByEmployeeCodeAndStoreCode(@Param("employeeCode") int employeeCode, @Param("storeCode") String storeCode);

    boolean existsByEmployeeCode(int employeeCode);
    boolean existsByEmployeeCodeAndStore_StoreCode(int employeeCode, String storeCode);
}
