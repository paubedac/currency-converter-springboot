package com.e1.application.service;

import java.util.List;

import com.e1.domain.model.Currency;

public interface CurrencyService {
    List<Currency> getAllCurrencies();
    Currency getCurrencyByCode(String code);
    Currency createCurrency(Currency currency);
    Currency updateCurrency(String code, Currency currency);
    void deleteCurrency(String code);
}
