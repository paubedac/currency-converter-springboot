package com.e1.domain.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class DomainModelTest {

    @Test
    public void shouldCreateCurrencyModel() {
        Currency currency = new Currency("CLP", "Chilean peso", "$");
        assertEquals("CLP", currency.code());
        assertEquals("Chilean peso", currency.name());
        assertEquals("$", currency.symbol());
    }
}

