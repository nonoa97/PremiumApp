package hu.norbi.mybeautifulpremium.dto.employee;

import jakarta.validation.constraints.Positive;

public record StoreDto(
        @Positive
        long id,
        String storeCode,
        String address) {
}
