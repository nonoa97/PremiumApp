package hu.norbi.mybeautifulpremium.dto.warranty;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record WarrantyRequestDto(
        @Positive
        int price,
        boolean isCorporate,
        @Min(value = 1)
        int multiplier,
        Integer durationInYears,
        @NotNull
        Long warrantyTypeId,
        @NotNull
        Long warrantyLevelId,
        @NotNull
        Long priceRangeId
) {
}
