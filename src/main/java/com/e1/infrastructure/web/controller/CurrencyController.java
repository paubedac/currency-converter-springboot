package com.e1.infrastructure.web.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.e1.application.service.CurrencyService;
import com.e1.domain.model.Currency;
import com.e1.infrastructure.web.dto.CurrencyRequestDto;
import com.e1.infrastructure.web.dto.CurrencyResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/currencies")
@Tag(name = "Currencies", description = "Currency related operations")
public class CurrencyController {
    
    private final CurrencyService currencyService;

    public CurrencyController(CurrencyService currencyService) {
        this.currencyService = currencyService;
    }

    @Operation(summary = "Get all the currencies", description = "Returns a list with all the available currencies")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Currency list successfully retrieved."),
        @ApiResponse(responseCode = "500", description = "Internal server error.")
    })
    @GetMapping
    public List<CurrencyResponseDto> getAllCurrencies() {
        return currencyService.getAllCurrencies().stream()
                .map(this::toResponse)
                .toList();
    }

    @Operation(summary = "Get currecy by code", description = "Retrieves currecy by code")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Currency successfully obtained"),
        @ApiResponse(responseCode = "404", description = "Currency not found"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping("/{id}")
    public ResponseEntity<CurrencyResponseDto> getCurrencyByCode(@PathVariable(name = "code") String code) {
        Currency currency = currencyService.getCurrencyByCode(code);
        return ResponseEntity.ok(toResponse(currency));
    }

    @Operation(summary = "Create a currency", description = "Create a new currency")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Currency successfully created"),
        @ApiResponse(responseCode = "400", description = "Invalid data"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @PostMapping
    public ResponseEntity<CurrencyResponseDto> createCurrency(@Valid @RequestBody CurrencyRequestDto request) {
        Currency currencyToCreate = new Currency(request.code(), request.name(), request.symbol());
        Currency created = currencyService.createCurrency(currencyToCreate);
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponse(created));
    }

    @Operation(summary = "Update currency", description = "Update currency by code")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Currency successfully updated"),
        @ApiResponse(responseCode = "400", description = "Invalid data"),
        @ApiResponse(responseCode = "404", description = "Currency not found"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @PutMapping("/{code}")
    public ResponseEntity<CurrencyResponseDto> updateCurrency(
            @PathVariable(name = "code") String code,
            @Valid @RequestBody CurrencyRequestDto request) {
        Currency currencyToUpdate = new Currency(request.code(), request.name(), request.symbol());
        Currency updated = currencyService.updateCurrency(code, currencyToUpdate);
        return ResponseEntity.ok(toResponse(updated));
    }

    @Operation(summary = "Delete currency", description = "Delete currency by code")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Currency successfully deleted"),
        @ApiResponse(responseCode = "404", description = "Currency not found"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @DeleteMapping("/{code}")
    public ResponseEntity<Void> deleteCurrency(@PathVariable(name = "code") String code) {
        currencyService.deleteCurrency(code);
        return ResponseEntity.noContent().build();
    }

    private CurrencyResponseDto toResponse(Currency currency) {
        return new CurrencyResponseDto(currency.code(), currency.name(), currency.symbol());
    }
}
