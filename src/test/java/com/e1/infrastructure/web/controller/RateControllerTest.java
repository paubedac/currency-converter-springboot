package com.e1.infrastructure.web.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.e1.application.service.RateService;
import com.e1.domain.exception.ResourceNotFoundException;
import com.e1.domain.model.Rate;

@WebMvcTest(RateController.class)
public class RateControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private RateService rateService;

    @Test
    public void shouldGetAllRates() throws Exception {
        Mockito.lenient().when(rateService.getAllRates()).thenReturn(List.of(new Rate("EUR", 0.92)));

        mockMvc.perform(get("/api/v1/currencies"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].code").value("EUR"))
                .andExpect(jsonPath("$[0].rate").value(0.92));
    }

    @Test
    public void shouldGetRateByCodeWhenExists() throws Exception {
        Mockito.lenient().when(rateService.getRateByCode("EUR")).thenReturn(new Rate("EUR", 0.92));

        mockMvc.perform(get("/api/v1/currencies/EUR"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value("EUR"))
                .andExpect(jsonPath("$.rate").value(0.92));
    }

    @Test
    public void shouldReturnNotFoundWhenRateDoesNotExist() throws Exception {
        Mockito.lenient().when(rateService.getRateByCode("ARS")).thenThrow(new ResourceNotFoundException("Rate not found"));

        mockMvc.perform(get("/api/v1/currencies/ARS"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value(404));
    }

    @Test
    public void shouldCreateRate() throws Exception {
        Mockito.lenient().when(rateService.createRate(any(Rate.class))).thenReturn(new Rate("USD", 1.0));

        String requestJson = """
                {
                    "code": "USD",
                    "rate": 1
                }
                """;

        mockMvc.perform(post("/api/v1/currencies")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.code").value("USD"))
                .andExpect(jsonPath("$.rate").value(1.0));
    }

    @Test
    public void shouldReturnBadRequestWhenCreateRateValidationFails() throws Exception {
        String invalidJson = """
                {
                    "code": "",
                    "rate": "",
                }
                """;

        mockMvc.perform(post("/api/v1/currencies")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value(400));
    }

    @Test
    public void shouldUpdateRate() throws Exception {
        when(rateService.updateRate(eq("EUR"), any(Rate.class))).thenReturn(new Rate("EUR", 0.92));

        String requestJson = """
                {
                    "code": "EUR",
                    "rate": 0.92
                }
                """;

        mockMvc.perform(put("/api/v1/currencies/EUR")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.rate").value(0.92));
    }

    @Test
    public void shouldDeleteRate() throws Exception {
        doNothing().when(rateService).deleteRate("EUR");

        mockMvc.perform(delete("/api/v1/currencies/EUR"))
                .andExpect(status().isNoContent());
    }

    @Test
    public void shouldReturnNotFoundWhenDeleteNonExistentRate() throws Exception {
        doThrow(new ResourceNotFoundException("Rate not found")).when(rateService).deleteRate("ARS");

        mockMvc.perform(delete("/api/v1/currencies/ARS"))
                .andExpect(status().isNotFound());
    }
}
