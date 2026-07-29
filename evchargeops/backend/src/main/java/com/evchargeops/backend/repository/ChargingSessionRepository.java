package com.evchargeops.backend.repository;

import com.evchargeops.backend.model.ChargingSession;
import com.evchargeops.backend.model.ChargingSessionStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ChargingSessionRepository
        extends JpaRepository<ChargingSession, Long> {

    List<ChargingSession> findByUserId(Long userId);

    List<ChargingSession> findByVehicleId(Long vehicleId);

    List<ChargingSession> findByChargerId(Long chargerId);

    List<ChargingSession> findByStatus(
            ChargingSessionStatus status
    );

    Optional<ChargingSession> findFirstByChargerIdAndStatus(
            Long chargerId,
            ChargingSessionStatus status
    );

    Optional<ChargingSession> findFirstByVehicleIdAndStatus(
            Long vehicleId,
            ChargingSessionStatus status
    );

    List<ChargingSession> findByUserIdAndStatus(
            Long userId,
            ChargingSessionStatus status
    );

    List<ChargingSession> findByChargerIdAndStatus(
            Long chargerId,
            ChargingSessionStatus status
    );
}