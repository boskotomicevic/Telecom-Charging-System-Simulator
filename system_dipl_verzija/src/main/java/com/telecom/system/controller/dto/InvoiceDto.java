package com.telecom.system.controller.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class InvoiceDto {

    private String msisdn;
    private LocalDate periodStart;
    private LocalDate periodEnd;
    private BigDecimal totalAmount;

    public InvoiceDto(
            String msisdn,
            LocalDate periodStart,
            LocalDate periodEnd,
            BigDecimal totalAmount
    ) {
        this.msisdn = msisdn;
        this.periodStart = periodStart;
        this.periodEnd = periodEnd;
        this.totalAmount = totalAmount;
    }

    public String getMsisdn() {
        return msisdn;
    }

    public LocalDate getPeriodStart() {
        return periodStart;
    }

    public LocalDate getPeriodEnd() {
        return periodEnd;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }
}