package com.evchargeops.backend.dto.chargingsession;

import com.evchargeops.backend.model.ChargingSessionStatus;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

public record ChargingSessionResponse(
        Long id,
        OffsetDateTime startedAt,
        OffsetDateTime endedAt,
        BigDecimal energyConsumedKwh,
        BigDecimal pricePerKwh,
        BigDecimal totalAmount,
        ChargingSessionStatus status,
        Long userId,
        String userName,
        Long vehicleId,
        String vehicleLicensePlate,
        Long chargerId,
        String chargerCode
) {
}