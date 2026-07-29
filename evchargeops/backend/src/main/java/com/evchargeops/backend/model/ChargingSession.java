package com.evchargeops.backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "charging_sessions")
public class ChargingSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(
            name = "started_at",
            nullable = false,
            updatable = false
    )
    private OffsetDateTime startedAt;

    @Column(name = "ended_at")
    private OffsetDateTime endedAt;

    @Column(
            name = "energy_consumed_kwh",
            precision = 12,
            scale = 3
    )
    private BigDecimal energyConsumedKwh;

    @Column(
            name = "price_per_kwh",
            precision = 12,
            scale = 4
    )
    private BigDecimal pricePerKwh;

    @Column(
            name = "total_amount",
            precision = 12,
            scale = 2
    )
    private BigDecimal totalAmount;

    @Enumerated(EnumType.STRING)
    @Column(
            name = "status",
            nullable = false,
            length = 30
    )
    private ChargingSessionStatus status;

    @ManyToOne(optional = false)
    @JoinColumn(
            name = "user_id",
            nullable = false
    )
    private User user;

    @ManyToOne(optional = false)
    @JoinColumn(
            name = "vehicle_id",
            nullable = false
    )
    private Vehicle vehicle;

    @ManyToOne(optional = false)
    @JoinColumn(
            name = "charger_id",
            nullable = false
    )
    private Charger charger;

    public ChargingSession() {
    }

    public ChargingSession(
            ChargingSessionStatus status,
            User user,
            Vehicle vehicle,
            Charger charger
    ) {
        this.status = status;
        this.user = user;
        this.vehicle = vehicle;
        this.charger = charger;
    }

    @PrePersist
    public void prePersist() {
        if (startedAt == null) {
            startedAt = OffsetDateTime.now();
        }

        if (status == null) {
            status = ChargingSessionStatus.IN_PROGRESS;
        }
    }

    public Long getId() {
        return id;
    }

    public OffsetDateTime getStartedAt() {
        return startedAt;
    }

    public OffsetDateTime getEndedAt() {
        return endedAt;
    }

    public void setEndedAt(OffsetDateTime endedAt) {
        this.endedAt = endedAt;
    }

    public BigDecimal getEnergyConsumedKwh() {
        return energyConsumedKwh;
    }

    public void setEnergyConsumedKwh(
            BigDecimal energyConsumedKwh
    ) {
        this.energyConsumedKwh = energyConsumedKwh;
    }

    public BigDecimal getPricePerKwh() {
        return pricePerKwh;
    }

    public void setPricePerKwh(
            BigDecimal pricePerKwh
    ) {
        this.pricePerKwh = pricePerKwh;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(
            BigDecimal totalAmount
    ) {
        this.totalAmount = totalAmount;
    }

    public ChargingSessionStatus getStatus() {
        return status;
    }

    public void setStatus(
            ChargingSessionStatus status
    ) {
        this.status = status;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public Charger getCharger() {
        return charger;
    }

    public void setCharger(Charger charger) {
        this.charger = charger;
    }
}