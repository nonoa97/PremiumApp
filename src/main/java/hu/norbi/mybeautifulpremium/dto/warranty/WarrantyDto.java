package hu.norbi.mybeautifulpremium.dto.warranty;


public record WarrantyDto(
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
