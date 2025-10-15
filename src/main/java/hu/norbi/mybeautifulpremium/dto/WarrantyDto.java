package hu.norbi.mybeautifulpremium.dto;


public record WarrantyDto(
        long id,
        int price,
        boolean isCorporate,
        int multiplier,
        PriceRangeDto priceRange,
        WarrantyLevelDto warrantyLevel,
        WarrantyTypeDto warrantyType
) {
}
