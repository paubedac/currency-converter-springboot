package com.e1.application;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import com.e1.application.service.CurrencyServiceImpl;
import com.e1.domain.exception.ResourceNotFoundException;
import com.e1.domain.model.Currency;
import com.e1.infrastructure.persistence.CurrencyEntity;
import com.e1.infrastructure.persistence.repository.CurrencyJpaRepository;

@ExtendWith(MockitoExtension.class)
public class CurrencyServiceImplTest {

    @Mock
    private CurrencyJpaRepository currencyJpaRepository;

    private CurrencyServiceImpl currencyService;

    @BeforeEach
    public void setUp() {
        currencyService = new CurrencyServiceImpl(currencyJpaRepository);
    }

    @Test
    public void shouldGetAllCurrencies() {
        CurrencyEntity entity = new CurrencyEntity("CLP", "Chilean peso", "$");
        Mockito.lenient().when(currencyJpaRepository.findAll()).thenReturn(List.of(entity));

        List<Currency> currencies = currencyService.getAllCurrencies();

        assertEquals(1, currencies.size());
        assertEquals("CLP", currencies.get(0).code());
        assertEquals("Chilean peso", currencies.get(0).name());
        assertEquals("$", currencies.get(0).symbol());
    }

    @Test
    public void shouldGetCurrencyByCodeWhenExists() {
        CurrencyEntity entity = new CurrencyEntity("CLP", "Chilean peso", "$");
        Mockito.lenient().when(currencyJpaRepository.findById("CLP")).thenReturn(Optional.of(entity));

        Currency currency = currencyService.getCurrencyByCode("CLP");

        assertNotNull(currency);
        assertEquals("CLP", currency.code());
        assertEquals("Chilean peso", currency.name());
        assertEquals("$", currency.symbol());
    }

    @Test
    public void shouldThrowWhenGetCurrencyByCodeNotFound() {
        Mockito.lenient().when(currencyJpaRepository.findById("ARS")).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> currencyService.getCurrencyByCode("ARS"));
    }

    @Test
    public void shouldCreateCurrency() {
        Currency input = new Currency("USD", "Dollar", "$");
        CurrencyEntity savedEntity = new CurrencyEntity("USD", "Dollar", "$");
        Mockito.lenient().when(currencyJpaRepository.save(any(CurrencyEntity.class))).thenReturn(savedEntity);

        Currency result = currencyService.createCurrency(input);

        assertNotNull(result);
        assertEquals("USD", result.code());
        assertEquals("Dollar", result.name());
        assertEquals("$", result.symbol());
        verify(currencyJpaRepository).save(any(CurrencyEntity.class));
    }

    @Test
    public void shouldUpdateCurrencyWhenExists() {
        Currency input = new Currency("CLP", "Chilean Peso", "$");
        CurrencyEntity existingEntity = new CurrencyEntity("CLP", "Chilean peso", "$");
        CurrencyEntity updatedEntity = new CurrencyEntity("CLP", "Chilean Peso", "$");

        Mockito.lenient().when(currencyJpaRepository.findById("CLP")).thenReturn(Optional.of(existingEntity));
        Mockito.lenient().when(currencyJpaRepository.save(existingEntity)).thenReturn(updatedEntity);

        Currency result = currencyService.updateCurrency("CLP", input);

        assertNotNull(result);
        assertEquals("CLP", result.code());
        assertEquals("Chilean Peso", result.name());
    }

    @Test
    public void shouldUpdateCurrencyWithNullName() {
        Currency input = new Currency( "CLP", null, null);
        CurrencyEntity existingEntity = new CurrencyEntity("CLP", "Chilean peso", "$");

        Mockito.lenient().when(currencyJpaRepository.findById("")).thenReturn(Optional.of(existingEntity));
        Mockito.lenient().when(currencyJpaRepository.save(existingEntity)).thenReturn(existingEntity);

        Currency result = currencyService.updateCurrency("CLP", input);

        assertNotNull(result);
        assertEquals("CLP", result.code());
        assertEquals("Chilean peso", result.name());
        assertEquals("$", result.symbol());
    }

    @Test
    public void shouldThrowWhenUpdateCurrencyNotFound() {
        Currency input = new Currency("UNK", "Unknown", "-");
        Mockito.lenient().when(currencyJpaRepository.findById("UNK")).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> currencyService.updateCurrency("UNK", input));
    }

    @Test
    public void shouldDeleteCurrencyWhenExists() {
        Mockito.lenient().when(currencyJpaRepository.existsById("CLP")).thenReturn(true);

        currencyService.deleteCurrency("CLP");

        verify(currencyJpaRepository).deleteById("CLP");
    }

    @Test
    public void shouldThrowWhenDeleteCurrencyNotFound() {
        Mockito.lenient().when(currencyJpaRepository.existsById("ARS")).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> currencyService.deleteCurrency("ARS"));
        verify(currencyJpaRepository, never()).deleteById("ARS");
    }
}
