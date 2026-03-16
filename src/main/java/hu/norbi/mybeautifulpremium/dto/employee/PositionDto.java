package hu.norbi.mybeautifulpremium.dto.employee;

import jakarta.validation.constraints.Positive;

public record PositionDto(
        @Positive
        long id,
        String positionName
) {
}
