package com.e1;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.boot.builder.SpringApplicationBuilder;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class ServletInitializerTest {

    @Test
    void testConfigure() {
        ServletInitializer servletInitializer = new ServletInitializer();
        SpringApplicationBuilder builder = mock(SpringApplicationBuilder.class);

        Mockito.lenient().when(builder.sources(CurrencyConverterApplication.class)).thenReturn(builder);

        SpringApplicationBuilder result = servletInitializer.configure(builder);

        assertNotNull(result);
        verify(builder).sources(CurrencyConverterApplication.class);
    }
}
