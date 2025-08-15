package com.yu.forexsystem.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.math.BigDecimal;

// CurrencyPair.java（货币对实体）
@Entity
public class CurrencyPair {
    @Id
    private String pairName; // 如"USD/CNY"
    private BigDecimal exchangeRate; // 使用BigDecimal避免浮点精度问题[5](@ref)
}
