package com.telecom.system.model.MediationModels;

import com.telecom.system.model.BillingModels.Invoice;
import com.telecom.system.model.ChargingModels.RatingRule;
import jakarta.persistence.*;
import org.springframework.cglib.core.Local;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;


@Entity
@Table(name = "sms_record")
public class SmsRecord {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sender_id", nullable = false)
    private Subscriber sender;


    @Column(nullable = false, length = 15)
    private String recipientMsisdn;


    @Column(nullable = false)
    private LocalDateTime sentTime;


    @Column(precision = 12, scale = 2)
    private BigDecimal cost;


    @Column(nullable = false)
    private String status;


    private String failureReason;



    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "rating_rule_id")
    private RatingRule ratingRule;



    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "invoice_id")
    private Invoice invoice;



    private LocalDateTime createdAt;



    public SmsRecord() {
    }



    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }



    public Subscriber getSender() {
        return sender;
    }

    public void setSender(Subscriber sender) {
        this.sender = sender;
    }



    public String getRecipientMsisdn() {
        return recipientMsisdn;
    }

    public void setRecipientMsisdn(String recipientMsisdn) {
        this.recipientMsisdn = recipientMsisdn;
    }



    public LocalDateTime getSentTime() {
        return sentTime;
    }

    public void setSentTime(LocalDateTime sentTime) {
        this.sentTime = sentTime;
    }



    public BigDecimal getCost() {
        return cost;
    }

    public void setCost(BigDecimal cost) {
        this.cost = cost;
    }



    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }



    public String getFailureReason() {
        return failureReason;
    }

    public void setFailureReason(String failureReason) {
        this.failureReason = failureReason;
    }



    public RatingRule getRatingRule() {
        return ratingRule;
    }

    public void setRatingRule(RatingRule ratingRule) {
        this.ratingRule = ratingRule;
    }



    public Invoice getInvoice() {
        return invoice;
    }

    public void setInvoice(Invoice invoice) {
        this.invoice = invoice;
    }



    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}