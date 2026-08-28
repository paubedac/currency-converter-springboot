package com.e1.application.service;

import java.util.List;

import com.e1.domain.model.Rate;

public interface RateService {
    List<Rate> getAllRates();
    Rate getRateByCode(String code);
    Rate createRate(Rate rate);
    Rate updateRate(String code, Rate rate);
    void deleteRate(String code);
}
