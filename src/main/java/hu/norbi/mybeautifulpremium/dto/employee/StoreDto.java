package hu.norbi.mybeautifulpremium.dto.employee;

import jakarta.validation.constraints.Positive;

public record StoreDto(
        @Positive
        Long id,
        String storeCode,
        String address) {
}
