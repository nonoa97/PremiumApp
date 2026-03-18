package hu.norbi.mybeautifulpremium.repository.sale;

import hu.norbi.mybeautifulpremium.model.sale.QWarrantySale;
import hu.norbi.mybeautifulpremium.model.sale.WarrantySale;
import hu.norbi.mybeautifulpremium.model.warranty.Warranty;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.data.querydsl.binding.QuerydslBinderCustomizer;
import org.springframework.data.querydsl.binding.QuerydslBindings;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

public interface WarrantySaleRepository extends
        JpaRepository<WarrantySale, Long>,
        QuerydslPredicateExecutor<WarrantySale>,
        QuerydslBinderCustomizer<QWarrantySale>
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
