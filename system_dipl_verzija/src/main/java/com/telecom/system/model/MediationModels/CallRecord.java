package com.telecom.system.model.MediationModels;


import com.telecom.system.model.BillingModels.Invoice;
import com.telecom.system.model.ChargingModels.RatingRule;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;


@Entity
@Table(name = "call_record")
public class CallRecord {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "caller_id", nullable = false)
    private Subscriber caller;


    @Column(nullable = false, length = 15)
    private String calleeMsisdn;


    @Column(nullable = false)
    private Long startTime;


    @Column(nullable = false)
    private Integer duration;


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




    public CallRecord() {
    }



    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }



    public Subscriber getCaller() {
        return caller;
    }

    public void setCaller(Subscriber caller) {
        this.caller = caller;
    }



    public String getCalleeMsisdn() {
        return calleeMsisdn;
    }

    public void setCalleeMsisdn(String calleeMsisdn) {
        this.calleeMsisdn = calleeMsisdn;
    }



    public Long getStartTime() {
        return startTime;
    }

    public void setStartTime(Long startTime) {
        this.startTime = startTime;
    }



    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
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