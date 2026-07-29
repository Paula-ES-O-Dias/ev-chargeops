package com.evchargeops.backend.dto.vehicle;

import com.evchargeops.backend.model.enums.ConnectorType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record VehicleResponse(
        Long id,
        String licensePlate,
        String manufacturer,
        String model,
        BigDecimal batteryCapacityKwh,
        ConnectorType connectorType,
        Boolean active,
        Long ownerId,
        String ownerName,
        LocalDateTime createdAt
) {
}