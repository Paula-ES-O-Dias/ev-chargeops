package com.evchargeops.backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Entity
@Table(name = "invoice_items")
public class InvoiceItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(
            name = "description",
            nullable = false,
            length = 255
    )
    private String description;

    @Column(
            name = "quantity",
            nullable = false,
            precision = 12,
            scale = 3
    )
    private BigDecimal quantity;

    @Column(
            name = "unit_price",
            nullable = false,
            precision = 12,
            scale = 4
    )
    private BigDecimal unitPrice;

    @Column(
            name = "total_price",
            nullable = false,
            precision = 12,
            scale = 2
    )
    private BigDecimal totalPrice;

    @ManyToOne(optional = false)
    @JoinColumn(
            name = "invoice_id",
            nullable = false
    )
    private Invoice invoice;

    @OneToOne(optional = false)
    @JoinColumn(
            name = "charging_session_id",
            nullable = false,
            unique = true
    )
    private ChargingSession chargingSession;

    public InvoiceItem() {
    }

    public InvoiceItem(
            String description,
            BigDecimal quantity,
            BigDecimal unitPrice,
            Invoice invoice,
            ChargingSession chargingSession
    ) {
        this.description = description;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.invoice = invoice;
        this.chargingSession = chargingSession;

        calculateTotalPrice();
    }

    public Long getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
        calculateTotalPrice();
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
        calculateTotalPrice();
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public Invoice getInvoice() {
        return invoice;
    }

    public void setInvoice(Invoice invoice) {
        this.invoice = invoice;
    }

    public ChargingSession getChargingSession() {
        return chargingSession;
    }

    public void setChargingSession(
            ChargingSession chargingSession
    ) {
        this.chargingSession = chargingSession;
    }

    public void calculateTotalPrice() {
        if (quantity == null || unitPrice == null) {
            this.totalPrice = null;
            return;
        }

        this.totalPrice = quantity
                .multiply(unitPrice)
                .setScale(2, RoundingMode.HALF_UP);
    }
}