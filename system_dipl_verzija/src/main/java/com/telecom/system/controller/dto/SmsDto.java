package com.telecom.system.controller.dto;


import java.math.BigDecimal;
import java.time.LocalDateTime;

public class SmsDto {

    private Long id;
    private Long senderId;
    private String senderMsisdn;
    private String recipientMsisdn;
    private LocalDateTime sentTime;
    private BigDecimal cost;
    private String status;
    private String failureReason;
    private Long ratingRuleId;
    private Long invoiceId;
    private LocalDateTime createdAt;

    public SmsDto() {
    }

    public SmsDto(
            Long id,
            Long senderId,
            String senderMsisdn,
            String recipientMsisdn,
            LocalDateTime sentTime,
            BigDecimal cost,
            String status,
            String failureReason,
            Long ratingRuleId,
            Long invoiceId,
            LocalDateTime createdAt
    ) {
        this.id = id;
        this.senderId = senderId;
        this.senderMsisdn = senderMsisdn;
        this.recipientMsisdn = recipientMsisdn;
        this.sentTime = sentTime;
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

    public Long getSenderId() {
        return senderId;
    }

    public String getSenderMsisdn() {
        return senderMsisdn;
    }

    public String getRecipientMsisdn() {
        return recipientMsisdn;
    }

    public LocalDateTime getSentTime() {
        return sentTime;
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