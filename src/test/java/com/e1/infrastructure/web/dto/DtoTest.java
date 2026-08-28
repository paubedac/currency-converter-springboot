package com.e1.infrastructure.web.dto;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;

public class DtoTest {

    @Test
    public void shouldCreateCurrencyDtos() {
        CurrencyRequestDto req = new CurrencyRequestDto("CLP", "Chilean peso", "$");
        assertEquals("CLP", req.code());
        assertEquals("Chilean peso", req.name());
        assertEquals("$", req.symbol());

        CurrencyResponseDto res = new CurrencyResponseDto("CLP", "Chilean peso", "$");
         assertEquals("CLP", res.code());
        assertEquals("Chilean peso", res.name());
        assertEquals("$", res.symbol());
    }

    @Test
    public void shouldCreateApiResponseAndErrorResponse() {
        ApiResponse okWithName = ApiResponse.ok("Message", "ResourceName");
        assertEquals(200, okWithName.status());
        assertEquals("Message", okWithName.message());
        assertEquals("ResourceName", okWithName.name());
        assertNotNull(okWithName.timestamp());

        ApiResponse okSimple = ApiResponse.ok("Message");
        assertEquals(200, okSimple.status());
        assertEquals("Message", okSimple.message());
        assertNull(okSimple.name());

        ApiResponse err = ApiResponse.error(400, "Error message");
        assertEquals(400, err.status());
        assertEquals("Error message", err.message());

        LocalDateTime now = LocalDateTime.now();
        ErrorResponse errResp = new ErrorResponse(404, "Not Found", now);
        assertEquals(404, errResp.code());
        assertEquals("Not Found", errResp.message());
        assertEquals(now, errResp.timestamp());
    }
}

