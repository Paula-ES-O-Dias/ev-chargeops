package com.evchargeops.backend.model;

import com.evchargeops.backend.model.enums.ConnectorType;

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
import jakarta.persistence.UniqueConstraint;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(
        name = "chargers",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_chargers_code",
                        columnNames = "code"
                )
        }
)
public class Charger {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String code;

    @Column(nullable = false, length = 120)
    private String name;

    @Column(
            name = "maximum_power_kw",
            nullable = false,
            precision = 10,
            scale = 2
    )
    private BigDecimal maximumPowerKw;

    @Enumerated(EnumType.STRING)
    @Column(
            name = "connector_type",
            nullable = false,
            length = 30
    )
    private ConnectorType connectorType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private ChargerStatus status;

    @Column(nullable = false)
    private Boolean active = true;

    @ManyToOne(optional = false)
    @JoinColumn(
            name = "unit_id",
            nullable = false
    )
    private Unit unit;

    @Column(
            name = "created_at",
            nullable = false,
            updatable = false
    )
    private OffsetDateTime createdAt;

    public Charger() {
    }

    public Charger(
            String code,
            String name,
            BigDecimal maximumPowerKw,
            ConnectorType connectorType,
            ChargerStatus status,
            Unit unit
    ) {
        this.code = code;
        this.name = name;
        this.maximumPowerKw = maximumPowerKw;
        this.connectorType = connectorType;
        this.status = status;
        this.unit = unit;
        this.active = true;
    }

    @PrePersist
    public void prePersist() {
        if (createdAt == null) {
            createdAt = OffsetDateTime.now();
        }

        if (active == null) {
            active = true;
        }

        if (status == null) {
            status = ChargerStatus.AVAILABLE;
        }
    }

    public Long getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getMaximumPowerKw() {
        return maximumPowerKw;
    }

    public void setMaximumPowerKw(BigDecimal maximumPowerKw) {
        this.maximumPowerKw = maximumPowerKw;
    }

    public ConnectorType getConnectorType() {
        return connectorType;
    }

    public void setConnectorType(ConnectorType connectorType) {
        this.connectorType = connectorType;
    }

    public ChargerStatus getStatus() {
        return status;
    }

    public void setStatus(ChargerStatus status) {
        this.status = status;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public Unit getUnit() {
        return unit;
    }

    public void setUnit(Unit unit) {
        this.unit = unit;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }
}