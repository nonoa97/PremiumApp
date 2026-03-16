package hu.norbi.mybeautifulpremium.repository.employee;

import hu.norbi.mybeautifulpremium.model.employee.Store;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StoreRepository extends JpaRepository<Store,Long> {

    Store findByStoreCode(String storeCode);
}
