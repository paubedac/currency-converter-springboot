package com.e1.infrastructure.persistence.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.e1.infrastructure.persistence.CurrencyEntity;

@Repository
public interface CurrencyJpaRepository extends JpaRepository<CurrencyEntity, String> {
    Optional<CurrencyEntity> findByCode(String code);
    boolean existsByCode(String code);
}
