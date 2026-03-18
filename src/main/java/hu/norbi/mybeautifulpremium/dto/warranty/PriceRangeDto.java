package hu.norbi.mybeautifulpremium.dto.warranty;

public record PriceRangeDto(
        Long id,
        int minPrice,
        int maxPrice
) {
}
