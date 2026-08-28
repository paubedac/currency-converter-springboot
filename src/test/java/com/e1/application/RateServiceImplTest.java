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

import com.e1.application.service.RateServiceImpl;
import com.e1.domain.exception.ResourceNotFoundException;
import com.e1.domain.model.Rate;
import com.e1.infrastructure.persistence.RateEntity;
import com.e1.infrastructure.persistence.repository.RateJpaRepository;

@ExtendWith(MockitoExtension.class)
public class RateServiceImplTest {

    @Mock
    private RateJpaRepository rateJpaRepository;

    private RateServiceImpl rateService;

    @BeforeEach
    public void setUp() {
        rateService = new RateServiceImpl(rateJpaRepository);
    }

    @Test
    public void shouldGetAllRates() {
        RateEntity entity = new RateEntity("CLP", 1.0);
        Mockito.lenient().when(rateJpaRepository.findAll()).thenReturn(List.of(entity));

        List<Rate> currencies = rateService.getAllRates();

        assertEquals(1, currencies.size());
        assertEquals("CLP", currencies.get(0).code());
        assertEquals(1.0, currencies.get(0).rate());
    }

    @Test
    public void shouldGetRateByCodeWhenExists() {
        RateEntity entity = new RateEntity("CLP", 1.0);
        Mockito.lenient().when(rateJpaRepository.findById("CLP")).thenReturn(Optional.of(entity));

        Rate rate = rateService.getRateByCode("CLP");

        assertNotNull(rate);
        assertEquals("CLP", rate.code());
        assertEquals(1.0, rate.rate());
    }

    @Test
    public void shouldThrowWhenGetRateByCodeNotFound() {
        Mockito.lenient().when(rateJpaRepository.findById("ARS")).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> rateService.getRateByCode("ARS"));
    }

    @Test
    public void shouldCreateRate() {
        Rate input = new Rate("USD", 1.0);
        RateEntity savedEntity = new RateEntity("USD", 1.0);
        Mockito.lenient().when(rateJpaRepository.save(any(RateEntity.class))).thenReturn(savedEntity);

        Rate result = rateService.createRate(input);

        assertNotNull(result);
        assertEquals("USD", result.code());
        assertEquals(1.0, result.rate());
        verify(rateJpaRepository).save(any(RateEntity.class));
    }

    @Test
    public void shouldUpdateRateWhenExists() {
        Rate input = new Rate("CLP", 1.0);
        RateEntity existingEntity = new RateEntity("CLP", 0.9);
        RateEntity updatedEntity = new RateEntity("CLP", 1.0);

        Mockito.lenient().when(rateJpaRepository.findById("CLP")).thenReturn(Optional.of(existingEntity));
        Mockito.lenient().when(rateJpaRepository.save(existingEntity)).thenReturn(updatedEntity);

        Rate result = rateService.updateRate("CLP", input);

        assertNotNull(result);
        assertEquals("CLP", result.code());
        assertEquals(1.0, result.rate());
    }

    @Test
    public void shouldUpdateRateWithNullName() {
        Rate input = new Rate( "CLP", null);
        RateEntity existingEntity = new RateEntity("CLP", 1.0);

        Mockito.lenient().when(rateJpaRepository.findById("")).thenReturn(Optional.of(existingEntity));
        Mockito.lenient().when(rateJpaRepository.save(existingEntity)).thenReturn(existingEntity);

        Rate result = rateService.updateRate("CLP", input);

        assertNotNull(result);
        assertEquals("CLP", result.code());
        assertEquals(1.0, result.rate());
    }

    @Test
    public void shouldThrowWhenUpdateRateNotFound() {
        Rate input = new Rate("UNK", 0.0);
        Mockito.lenient().when(rateJpaRepository.findById("UNK")).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> rateService.updateRate("UNK", input));
    }

    @Test
    public void shouldDeleteRateWhenExists() {
        Mockito.lenient().when(rateJpaRepository.existsById("CLP")).thenReturn(true);

        rateService.deleteRate("CLP");

        verify(rateJpaRepository).deleteById("CLP");
    }

    @Test
    public void shouldThrowWhenDeleteRateNotFound() {
        Mockito.lenient().when(rateJpaRepository.existsById("ARS")).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> rateService.deleteRate("ARS"));
        verify(rateJpaRepository, never()).deleteById("ARS");
    }
}
