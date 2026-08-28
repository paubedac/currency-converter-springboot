package com.e1.infrastructure.web.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

class ApiResponseTest {
    @Test
    void testOkWithMessageAndName() {
        ApiResponse response = ApiResponse.ok("Success", "Operation was successful");
        assertEquals(200, response.status());
        assertEquals("Success", response.message());
        assertEquals("Operation was successful", response.name());
        assertNotNull(response.timestamp());
    }

    @Test
    void testOkWithMessageOnly() {
        ApiResponse response = ApiResponse.ok("Operation completed");
        assertEquals(200, response.status());
        assertEquals("Operation completed", response.message());
        assertNull(response.name());
        assertNotNull(response.timestamp());
    }

    @Test
    void testError() {
        ApiResponse response = ApiResponse.error(400, "Request error");
        assertEquals(400, response.status());
        assertEquals("Request error", response.message());
        assertNull(response.name());
        assertNotNull(response.timestamp());
    }
}