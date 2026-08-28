package com.e1.infrastructure.web.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Currency responsa data")
public record CurrencyResponseDto(
    @Schema(description = "Currency code", example = "CLP")
    String code,

    @Schema(description = "Curerncy name", example = "Chilean peso")
    String name,

    @Schema(description = "Currency symbol", example = "$")
    String symbol
) {
}