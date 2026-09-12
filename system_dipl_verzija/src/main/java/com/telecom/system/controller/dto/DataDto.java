package com.telecom.system.controller.dto;


import java.math.BigDecimal;
import java.time.LocalDateTime;

public class DataDto {

    private Long id;
    private Long subscriberId;
    private String subscriberMsisdn;
    private LocalDateTime startTime;
    private double dataUsage;
    private BigDecimal cost;
    private String status;
    private String failureReason;
    private Long ratingRuleId;
    private Long invoiceId;

    public DataDto() {
    }

    public DataDto(
            Long id,
            Long subscriberId,
            String subscriberMsisdn,
            LocalDateTime startTime,
            double dataUsage,
            BigDecimal cost,
            String status,
            String failureReason,
            Long ratingRuleId,
            Long invoiceId
    ) {
        this.id = id;
        this.subscriberId = subscriberId;
        this.subscriberMsisdn = subscriberMsisdn;
        this.startTime = startTime;
        this.dataUsage = dataUsage;
        this.cost = cost;
        this.status = status;
        this.failureReason = failureReason;
        this.ratingRuleId = ratingRuleId;
        this.invoiceId = invoiceId;
    }

    public Long getId() {
        return id;
    }

    public Long getSubscriberId() {
        return subscriberId;
    }

    public String getSubscriberMsisdn() {
        return subscriberMsisdn;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public double getDataUsage() {
        return dataUsage;
    }

    public BigDecimal getCost() {
        return cost;
    }

    public String getStatus() {
        return status;
    }

    public String getFailureReason() {
        return failureReason;
    }

    public Long getRatingRuleId() {
        return ratingRuleId;
    }

    public Long getInvoiceId() {
        return invoiceId;
    }
}