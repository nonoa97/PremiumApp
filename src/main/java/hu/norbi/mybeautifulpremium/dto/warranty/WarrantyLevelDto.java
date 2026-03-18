package hu.norbi.mybeautifulpremium.dto.warranty;

public record WarrantyLevelDto(
        Long id,
        String level,
        boolean isMonthly
) {
}
