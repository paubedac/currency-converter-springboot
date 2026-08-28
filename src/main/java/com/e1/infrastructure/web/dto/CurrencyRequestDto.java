package com.e1.infrastructure.web.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "Information required to create or update a currency")
public record CurrencyRequestDto(
    @Schema(description = "Currency Code", example = "CLP")
    @NotBlank(message = "Currency code is required")
    String code,

    @Schema(description = "Currency name", example = "Chilean peso")
    @NotBlank(message = "Currency name is required")
    String name,

    @Schema(description = "Currency symbol", example = "$")
    @NotBlank(message = "Currency symbol is required")
    String symbol
) {
}
