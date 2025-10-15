package hu.norbi.mybeautifulpremium.dto.warranty;

public record WarrantyLevelDto(
        long id,
        String level,
        boolean isMonthly
) {
}
