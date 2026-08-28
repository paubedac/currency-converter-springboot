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

import com.e1.application.service.CurrencyService;
import com.e1.domain.exception.ResourceNotFoundException;
import com.e1.domain.model.Currency;

@WebMvcTest(CurrencyController.class)
public class CurrencyControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CurrencyService currencyService;

    @Test
    public void shouldGetAllCurrencies() throws Exception {
        Mockito.lenient().when(currencyService.getAllCurrencies()).thenReturn(List.of(new Currency("CLP", "Chilean peso", "$")));

        mockMvc.perform(get("/api/v1/currencies"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].code").value("CLP"))
                .andExpect(jsonPath("$[0].name").value("Chilean peso"))
                .andExpect(jsonPath("$[0].symbol").value("$"));
    }

    @Test
    public void shouldGetCurrencyByCodeWhenExists() throws Exception {
        Mockito.lenient().when(currencyService.getCurrencyByCode("CLP")).thenReturn(new Currency("CLP", "Chilean peso", "$"));

        mockMvc.perform(get("/api/v1/currencies/CLP"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value("CLP"))
                .andExpect(jsonPath("$.name").value("Chilean peso"))
                .andExpect(jsonPath("$.symbol").value("$"));
    }

    @Test
    public void shouldReturnNotFoundWhenCurrencyDoesNotExist() throws Exception {
        Mockito.lenient().when(currencyService.getCurrencyByCode("ARS")).thenThrow(new ResourceNotFoundException("Currency not found"));

        mockMvc.perform(get("/api/v1/currencies/ARS"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value(404));
    }

    @Test
    public void shouldCreateCurrency() throws Exception {
        Mockito.lenient().when(currencyService.createCurrency(any(Currency.class))).thenReturn(new Currency("USD", "Dollar", "$"));

        String requestJson = """
                {
                    "code": "USD",
                    "name": "Dollar",
                    "symbol": "$"
                }
                """;

        mockMvc.perform(post("/api/v1/currencies")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.code").value("USD"))
                .andExpect(jsonPath("$.name").value("Dollar"))
                .andExpect(jsonPath("$.symbol").value("$"));
    }

    @Test
    public void shouldReturnBadRequestWhenCreateCurrencyValidationFails() throws Exception {
        String invalidJson = """
                {
                    "code": "",
                    "name": "",
                    "symbol": ""
                }
                """;

        mockMvc.perform(post("/api/v1/currencies")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value(400));
    }

    @Test
    public void shouldUpdateCurrency() throws Exception {
        when(currencyService.updateCurrency(eq("CLP"), any(Currency.class))).thenReturn(new Currency("CLP", "Chilean Peso", "$"));

        String requestJson = """
                {
                    "code": "CLP",
                    "name": "Chilean Peso",
                    "symbol": "$"
                }
                """;

        mockMvc.perform(put("/api/v1/currencies/CLP")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Chilean Peso"));
    }

    @Test
    public void shouldDeleteCurrency() throws Exception {
        doNothing().when(currencyService).deleteCurrency("CLP");

        mockMvc.perform(delete("/api/v1/currencies/CLP"))
                .andExpect(status().isNoContent());
    }

    @Test
    public void shouldReturnNotFoundWhenDeleteNonExistentCurrency() throws Exception {
        doThrow(new ResourceNotFoundException("Currency not found")).when(currencyService).deleteCurrency("ARS");

        mockMvc.perform(delete("/api/v1/currencies/ARS"))
                .andExpect(status().isNotFound());
    }
}
