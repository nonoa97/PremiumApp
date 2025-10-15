package hu.norbi.mybeautifulpremium.repository.warranty;


import hu.norbi.mybeautifulpremium.model.warranty.QWarranty;
import hu.norbi.mybeautifulpremium.model.warranty.Warranty;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.data.querydsl.binding.QuerydslBinderCustomizer;
import org.springframework.data.querydsl.binding.QuerydslBindings;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface WarrantyRepository extends
        JpaRepository<Warranty, Long>,
        QuerydslPredicateExecutor<Warranty>,
        QuerydslBinderCustomizer<QWarranty>{

    @Override
    default void customize(QuerydslBindings bindings, QWarranty warranty) {}

                           @EntityGraph(attributePaths = {"warrantyType", "warrantyLevel", "priceRange"})
    @Query("SELECT w FROM Warranty w WHERE w IN :warranties")
    List<Warranty> findAllWithRelations(@Param("warranties") List<Warranty> warranties);


}
