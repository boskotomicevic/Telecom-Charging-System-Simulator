package com.telecom.system.controller.dto;


import java.math.BigDecimal;
import java.time.LocalDateTime;

public class CallDto {

    private Long id;
    private Long callerId;
    private String callerMsisdn;
    private String calleeMsisdn;
    private Long startTime;
    private Integer duration;
    private BigDecimal cost;
    private String status;
    private String failureReason;
    private Long ratingRuleId;
    private Long invoiceId;
    private LocalDateTime createdAt;

    public CallDto() {
    }

    public CallDto(
            Long id,
            Long callerId,
            String callerMsisdn,
            String calleeMsisdn,
            Long startTime,
            Integer duration,
            BigDecimal cost,
            String status,
            String failureReason,
            Long ratingRuleId,
            Long invoiceId,
            LocalDateTime createdAt
    ) {
        this.id = id;
        this.callerId = callerId;
        this.callerMsisdn = callerMsisdn;
        this.calleeMsisdn = calleeMsisdn;
        this.startTime = startTime;
        this.duration = duration;
        this.cost = cost;
        this.status = status;
        this.failureReason = failureReason;
        this.ratingRuleId = ratingRuleId;
        this.invoiceId = invoiceId;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public Long getCallerId() {
        return callerId;
    }

    public String getCallerMsisdn() {
        return callerMsisdn;
    }

    public String getCalleeMsisdn() {
        return calleeMsisdn;
    }

    public Long getStartTime() {
        return startTime;
    }

    public Integer getDuration() {
        return duration;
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

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}