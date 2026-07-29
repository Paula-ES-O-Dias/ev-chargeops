package com.evchargeops.backend.mapper;

import com.evchargeops.backend.dto.chargingsession.ChargingSessionResponse;
import com.evchargeops.backend.model.ChargingSession;

public final class ChargingSessionMapper {

    private ChargingSessionMapper() {
    }

    public static ChargingSessionResponse toResponse(
            ChargingSession session
    ) {

        return new ChargingSessionResponse(
                session.getId(),
                session.getStartedAt(),
                session.getEndedAt(),
                session.getEnergyConsumedKwh(),
                session.getPricePerKwh(),
                session.getTotalAmount(),
                session.getStatus(),

                session.getUser().getId(),
                session.getUser().getName(),

                session.getVehicle().getId(),
                session.getVehicle().getLicensePlate(),

                session.getCharger().getId(),
                session.getCharger().getCode()
        );
    }
}