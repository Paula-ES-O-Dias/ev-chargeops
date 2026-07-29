package com.evchargeops.backend.dto.charger;

import com.evchargeops.backend.model.ChargerStatus;
import com.evchargeops.backend.model.enums.ConnectorType;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

public record ChargerResponse(
        Long id,
        String code,
        String name,
        BigDecimal maximumPowerKw,
        ConnectorType connectorType,
        ChargerStatus status,
        Boolean active,
        Long unitId,
        String unitName,
        OffsetDateTime createdAt
) {
}