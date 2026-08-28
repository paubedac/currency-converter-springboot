package com.e1.infrastructure.persistence.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.e1.infrastructure.persistence.RateEntity;

@Repository
public interface RateJpaRepository extends JpaRepository<RateEntity, String> {
    Optional<RateEntity> findByCode(String code);
    boolean existsByCode(String code);
}
