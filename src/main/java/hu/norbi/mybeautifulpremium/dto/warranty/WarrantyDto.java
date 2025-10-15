package hu.norbi.mybeautifulpremium.dto.warranty;


public record WarrantyDto(
        long id,
        int price,
        boolean isCorporate,
        int multiplier,
        int durationInYears,
        PriceRangeDto priceRange,
        WarrantyLevelDto warrantyLevel,
        WarrantyTypeDto warrantyType
) {
}
