package com.e1.infrastructure.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "rates")
public class RateEntity {
    @Id
    @Column(unique = true, nullable = false)
    private String code;

    @Column(nullable = false)
    private Double rate;

    public RateEntity() {}

    public RateEntity(String code, Double rate) {
        this.code = code;
        this.rate = rate;
    }

    public String getCode() {return code; }
    public Double getRate() { return rate; }

    public void setCode(String code) { this.code = code; }
    public void setRate(Double rate) { this.rate = rate; }
}
