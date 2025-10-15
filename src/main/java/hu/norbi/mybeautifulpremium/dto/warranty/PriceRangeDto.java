package hu.norbi.mybeautifulpremium.dto.warranty;

public record PriceRangeDto(
        long id,
        int minPrice,
        int maxPrice
) {
}
