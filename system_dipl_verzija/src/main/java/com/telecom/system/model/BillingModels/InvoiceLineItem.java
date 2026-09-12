package com.telecom.system.model.BillingModels;



import jakarta.persistence.*;
import java.math.BigDecimal;


@Entity
@Table(name = "invoice_line_item")
public class InvoiceLineItem {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;



    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "invoice_id", nullable = false)
    private Invoice invoice;



    @Column(nullable = false, length = 10)
    private String eventType;



    @Column(nullable = false)
    private Long eventId;



    private String description;



    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal amount;




    public InvoiceLineItem() {
    }




    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }




    public Invoice getInvoice() {
        return invoice;
    }

    public void setInvoice(Invoice invoice) {
        this.invoice = invoice;
    }




    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }




    public Long getEventId() {
        return eventId;
    }

    public void setEventId(Long eventId) {
        this.eventId = eventId;
    }




    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }




    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}