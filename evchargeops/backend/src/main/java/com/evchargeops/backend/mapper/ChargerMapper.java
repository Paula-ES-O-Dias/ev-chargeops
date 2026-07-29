package com.evchargeops.backend.mapper;

import com.evchargeops.backend.dto.charger.ChargerResponse;
import com.evchargeops.backend.dto.charger.CreateChargerRequest;
import com.evchargeops.backend.model.Charger;

public final class ChargerMapper {

    private ChargerMapper() {
    }

    public static Charger toEntity(CreateChargerRequest request) {

        Charger charger = new Charger();

        charger.setCode(request.code());
        charger.setName(request.name());
        charger.setMaximumPowerKw(request.maximumPowerKw());
        charger.setConnectorType(request.connectorType());
        charger.setStatus(request.status());

        return charger;
    }

    public static ChargerResponse toResponse(Charger charger) {

        return new ChargerResponse(
                charger.getId(),
                charger.getCode(),
                charger.getName(),
                charger.getMaximumPowerKw(),
                charger.getConnectorType(),
                charger.getStatus(),
                charger.getActive(),
                charger.getUnit().getId(),
                charger.getUnit().getName(),
                charger.getCreatedAt()
        );
    }
}