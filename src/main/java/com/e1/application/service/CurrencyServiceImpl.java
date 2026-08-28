package com.e1.application.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.e1.domain.exception.ResourceNotFoundException;
import com.e1.domain.model.Currency;
import com.e1.infrastructure.persistence.CurrencyEntity;
import com.e1.infrastructure.persistence.repository.CurrencyJpaRepository;


@Service
public class CurrencyServiceImpl implements CurrencyService{
    private final CurrencyJpaRepository currencyJpaRepository;

    public CurrencyServiceImpl(CurrencyJpaRepository currencyJpaRepository) {
        this.currencyJpaRepository = currencyJpaRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Currency> getAllCurrencies() {
        return currencyJpaRepository.findAll().stream()
                .map(this::toDomain)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Currency getCurrencyByCode(String code) {
        CurrencyEntity entity = currencyJpaRepository.findByCode(code)
                .orElseThrow(() -> new ResourceNotFoundException("Currency with code '" + code + "' not found"));
        return toDomain(entity);
    }

    @Override
    @Transactional
    public Currency createCurrency(Currency currency) {
        CurrencyEntity entity = new CurrencyEntity(currency.code(), currency.name(), currency.symbol());
        CurrencyEntity saved = currencyJpaRepository.save(entity);
        return toDomain(saved);
    }

    @Override
    @Transactional
    public Currency updateCurrency(String code, Currency currency) {
        CurrencyEntity entity = currencyJpaRepository.findById(code)
                .orElseThrow(() -> new ResourceNotFoundException("Currency with code '" + code + "' not found"));
        if (currency.code() != null) {
            entity.setCode(currency.code());
        }
        if (currency.name() != null) {
            entity.setName(currency.name());
        }
        if (currency.symbol() != null) {
            entity.setName(currency.symbol());
        }
        CurrencyEntity updated = currencyJpaRepository.save(entity);
        return toDomain(updated);
    }

    @Override
    @Transactional
    public void deleteCurrency(String code) {
        if (!currencyJpaRepository.existsByCode(code)) {
            throw new ResourceNotFoundException("Currency with code '" + code + "' not found");
        }
        currencyJpaRepository.deleteById(code);
    }


    private Currency toDomain(CurrencyEntity entity) {
        return new Currency(entity.getCode(), entity.getName(), entity.getSymbol());
    }
}
