package hu.norbi.mybeautifulpremium.repository.warranty;

import hu.norbi.mybeautifulpremium.model.warranty.PriceRange;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PriceRangeRepository extends JpaRepository<PriceRange, Long> {
}
