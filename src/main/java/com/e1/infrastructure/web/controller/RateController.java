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

import com.e1.application.service.RateService;
import com.e1.domain.model.Rate;
import com.e1.infrastructure.web.dto.RateRequestDto;
import com.e1.infrastructure.web.dto.RateResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/rates")
@Tag(name = "Rates", description = "Currency rates related operations")
public class RateController {
    
    private final RateService rateService;

    public RateController(RateService rateService) {
        this.rateService = rateService;
    }

    @Operation(summary = "Get all the currency rates", description = "Returns a list with all the available currency rates")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Currency rates list successfully retrieved."),
        @ApiResponse(responseCode = "500", description = "Internal server error.")
    })
    @GetMapping
    public List<RateResponseDto> getAllRates() {
        return rateService.getAllRates().stream()
                .map(this::toResponse)
                .toList();
    }

    @Operation(summary = "Get currency rate by code", description = "Retrieves currecy rate by code")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Currency rate successfully obtained"),
        @ApiResponse(responseCode = "404", description = "Currency rate not found"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping("/{id}")
    public ResponseEntity<RateResponseDto> getRateByCode(@PathVariable(name = "code") String code) {
        Rate rate = rateService.getRateByCode(code);
        return ResponseEntity.ok(toResponse(rate));
    }

    @Operation(summary = "Create a currency rate", description = "Create a new currency rate")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Currency rate successfully created"),
        @ApiResponse(responseCode = "400", description = "Invalid data"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @PostMapping
    public ResponseEntity<RateResponseDto> createCurrency(@Valid @RequestBody RateRequestDto request) {
        Rate rateToCreate = new Rate(request.code(), request.rate());
        Rate created = rateService.createRate(rateToCreate);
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
    public ResponseEntity<RateResponseDto> updateCurrency(
            @PathVariable(name = "code") String code,
            @Valid @RequestBody RateRequestDto request) {
        Rate rateToUpdate = new Rate(request.code(), request.rate());
        Rate updated = rateService.updateRate(code, rateToUpdate);
        return ResponseEntity.ok(toResponse(updated));
    }

    @Operation(summary = "Delete currency", description = "Delete currency by code")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Currency successfully deleted"),
        @ApiResponse(responseCode = "404", description = "Currency not found"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @DeleteMapping("/{code}")
    public ResponseEntity<Void> deleteRate(@PathVariable(name = "code") String code) {
        rateService.deleteRate(code);
        return ResponseEntity.noContent().build();
    }

    private RateResponseDto toResponse(Rate rate) {
        return new RateResponseDto(rate.code(), rate.rate());
    }
}
