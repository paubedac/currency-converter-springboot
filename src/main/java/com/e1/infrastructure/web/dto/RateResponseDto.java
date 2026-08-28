package com.e1.infrastructure.web.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Currency rate responsa data")
public record RateResponseDto(
    @Schema(description = "Currency code", example = "EUR")
    String code,

    @Schema(description = "Curerncy rate", example = "0.92")
    Double rate
) {
}