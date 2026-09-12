package com.telecom.system.controller.dto;


import java.math.BigDecimal;
import java.time.LocalDateTime;

public class SubscriberDto {

    private Long id;
    private String msisdn;
    private BigDecimal balance;
    private String status;
    private Integer version;
    private LocalDateTime createdAt;

    public SubscriberDto() {
    }

    public SubscriberDto(
            Long id,
            String msisdn,
            BigDecimal balance,
            String status,
            Integer version,
            LocalDateTime createdAt
    ) {
        this.id = id;
        this.msisdn = msisdn;
        this.balance = balance;
        this.status = status;
        this.version = version;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public String getMsisdn() {
        return msisdn;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public String getStatus() {
        return status;
    }

    public Integer getVersion() {
        return version;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}