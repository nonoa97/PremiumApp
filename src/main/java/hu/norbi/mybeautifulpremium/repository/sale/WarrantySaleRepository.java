package hu.norbi.mybeautifulpremium.repository.sale;


import hu.norbi.mybeautifulpremium.model.sale.WarrantySale;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface WarrantySaleRepository extends
        JpaRepository<WarrantySale, Long>,
        QuerydslPredicateExecutor<WarrantySale>
{

    @EntityGraph(attributePaths = {"employee", "warranty", "store"})
    @Query("SELECT ws FROM WarrantySale ws WHERE ws IN :sales")
    List<WarrantySale> findAllWithRelations(@Param("sales") List<WarrantySale> sales);

    @EntityGraph(attributePaths = {"employee", "warranty", "store"})
    @Query("SELECT ws FROM WarrantySale ws WHERE ws.employee.employeeCode = :employeeCode")
    List<WarrantySale> findAllByEmployee(@Param("employeeCode") int employeeCode);

    @EntityGraph(attributePaths = {"employee"})
    @Query("SELECT ws FROM WarrantySale ws WHERE ws.id = :id")
    Optional<WarrantySale> findByIdWithEmployee(@Param("id") long id);

    @EntityGraph(attributePaths = {"employee", "warranty", "store"})
    @Query("SELECT ws FROM WarrantySale ws WHERE ws.store.storeCode = :storeCode")
    List<WarrantySale> findByStoreCode(@Param("storeCode") String storeCode);
}
