package hu.norbi.mybeautifulpremium.dto.warranty;


import jakarta.validation.constraints.NotNull;

public record WarrantyDto(
        @NotNull
        Long id,
        int price,
        boolean isCorporate,
        int multiplier,
        Integer durationInYears,
        PriceRangeDto priceRange,
        WarrantyLevelDto warrantyLevel,
        WarrantyTypeDto warrantyType
) {
}
