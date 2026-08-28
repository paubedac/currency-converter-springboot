package com.e1.infrastructure.web.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

@Schema(description = "Information required to create or update a currency rate")
public record RateRequestDto(
    @Schema(description = "Currency code", example = "EUR")
    @NotBlank(message = "Currency code is required")
    String code,

    @Schema(description = "Rate", example = "0.92")
    @NotNull(message = "Rate is required")
    @PositiveOrZero(message = "Rate cannot be negative")
    Double rate
) {
}
