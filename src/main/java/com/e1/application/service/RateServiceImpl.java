package com.e1.application.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.e1.domain.exception.ResourceNotFoundException;
import com.e1.domain.model.Rate;
import com.e1.infrastructure.persistence.RateEntity;
import com.e1.infrastructure.persistence.repository.RateJpaRepository;


@Service
public class RateServiceImpl implements RateService{
    private final RateJpaRepository rateJpaRepository;

    public RateServiceImpl(RateJpaRepository rateJpaRepository) {
        this.rateJpaRepository = rateJpaRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Rate> getAllRates() {
        return rateJpaRepository.findAll().stream()
                .map(this::toDomain)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Rate getRateByCode(String code) {
        RateEntity entity = rateJpaRepository.findByCode(code)
                .orElseThrow(() -> new ResourceNotFoundException("Currency with code '" + code + "' not found"));
        return toDomain(entity);
    }

    @Override
    @Transactional
    public Rate createRate(Rate rate) {
        RateEntity entity = new RateEntity(rate.code(), rate.rate());
        RateEntity saved = rateJpaRepository.save(entity);
        return toDomain(saved);
    }

    @Override
    @Transactional
    public Rate updateRate(String code, Rate rate) {
        RateEntity entity = rateJpaRepository.findById(code)
                .orElseThrow(() -> new ResourceNotFoundException("Currency rate with code '" + code + "' not found"));
        if (rate.code() != null) {
            entity.setCode(rate.code());
        }
        if (rate.rate() != null) {
            entity.setRate(rate.rate());
        }
        RateEntity updated = rateJpaRepository.save(entity);
        return toDomain(updated);
    }

    @Override
    @Transactional
    public void deleteRate(String code) {
        if (!rateJpaRepository.existsByCode(code)) {
            throw new ResourceNotFoundException("Currency rate with code '" + code + "' not found");
        }
        rateJpaRepository.deleteById(code);
    }


    private Rate toDomain(RateEntity entity) {
        return new Rate(entity.getCode(), entity.getRate());
    }
}
