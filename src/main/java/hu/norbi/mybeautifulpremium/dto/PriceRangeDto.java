package hu.norbi.mybeautifulpremium.dto;

public record PriceRangeDto(
        long id,
        int minPrice,
        int maxPrice
) {
}
