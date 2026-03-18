package hu.norbi.mybeautifulpremium.service;

import hu.norbi.mybeautifulpremium.dto.employee.StoreDto;
import hu.norbi.mybeautifulpremium.model.employee.Store;
import hu.norbi.mybeautifulpremium.repository.employee.StoreRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StoreService {
    private final StoreRepository storeRepository;

    public List<Store> findAll() {
        return storeRepository.findAll();
    }

    public Store findById(long id) {
        return storeRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Store not found")
        );
    }

    @Transactional
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    public Store save(Store store) {
       return storeRepository.save(store);
    }

    @Transactional
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    public Store update(StoreDto storeDto) {
        Store existingStore = findById(storeDto.id());
        if(storeDto.storeCode() != null) {
            existingStore.setStoreCode(storeDto.storeCode());
        }
        if(storeDto.address() != null) {
            existingStore.setAddress(storeDto.address());
        }
        return existingStore;
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    public Store findByStoreCode(String storeCode) {
        return storeRepository.findByStoreCode(storeCode);
    }
}
