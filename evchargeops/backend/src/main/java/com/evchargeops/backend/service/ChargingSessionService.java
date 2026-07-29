package com.evchargeops.backend.service;

import com.evchargeops.backend.exception.BusinessRuleException;
import com.evchargeops.backend.exception.DuplicateResourceException;
import com.evchargeops.backend.exception.ResourceNotFoundException;
import com.evchargeops.backend.model.Charger;
import com.evchargeops.backend.model.ChargerStatus;
import com.evchargeops.backend.model.ChargingSession;
import com.evchargeops.backend.model.ChargingSessionStatus;
import com.evchargeops.backend.model.User;
import com.evchargeops.backend.model.Vehicle;
import com.evchargeops.backend.repository.ChargingSessionRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.OffsetDateTime;
import java.util.List;

@Service
public class ChargingSessionService {

    private final ChargingSessionRepository repository;
    private final UserService userService;
    private final VehicleService vehicleService;
    private final ChargerService chargerService;

    public ChargingSessionService(
            ChargingSessionRepository repository,
            UserService userService,
            VehicleService vehicleService,
            ChargerService chargerService
    ) {
        this.repository = repository;
        this.userService = userService;
        this.vehicleService = vehicleService;
        this.chargerService = chargerService;
    }

    @Transactional
    public ChargingSession create(
            Long userId,
            Long vehicleId,
            Long chargerId
    ) {
        User user = userService.findById(userId);

        Vehicle vehicle =
                vehicleService.findEntityById(vehicleId);

        Charger charger =
                chargerService.findEntityById(chargerId);

        if (!vehicle.getOwner().getId().equals(user.getId())) {
            throw new BusinessRuleException(
                    "O veículo informado não pertence ao usuário."
            );
        }

        if (!Boolean.TRUE.equals(charger.getActive())) {
            throw new BusinessRuleException(
                    "O carregador informado está desativado."
            );
        }

        if (charger.getStatus() != ChargerStatus.AVAILABLE) {
            throw new BusinessRuleException(
                    "O carregador não está disponível."
            );
        }

        repository.findFirstByVehicleIdAndStatus(
                vehicleId,
                ChargingSessionStatus.IN_PROGRESS
        ).ifPresent(session -> {
            throw new DuplicateResourceException(
                    "O veículo já possui uma sessão em andamento."
            );
        });

        repository.findFirstByChargerIdAndStatus(
                chargerId,
                ChargingSessionStatus.IN_PROGRESS
        ).ifPresent(session -> {
            throw new DuplicateResourceException(
                    "O carregador já está em utilização."
            );
        });

        ChargingSession session =
                new ChargingSession();

        session.setUser(user);
        session.setVehicle(vehicle);
        session.setCharger(charger);
        session.setStatus(
                ChargingSessionStatus.IN_PROGRESS
        );

        chargerService.updateStatus(
                chargerId,
                ChargerStatus.IN_USE
        );

        return repository.save(session);
    }

    @Transactional(readOnly = true)
    public ChargingSession findEntityById(Long id) {
        return repository
                .findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Sessão não encontrada com o ID: "
                                        + id
                        )
                );
    }

    @Transactional(readOnly = true)
    public ChargingSession findById(Long id) {
        return findEntityById(id);
    }

    @Transactional(readOnly = true)
    public List<ChargingSession> findAll() {
        return repository.findAll();
    }

    @Transactional
    public ChargingSession finish(
            Long sessionId,
            BigDecimal energyConsumedKwh,
            BigDecimal pricePerKwh
    ) {
        ChargingSession session =
                findEntityById(sessionId);

        if (session.getStatus()
                != ChargingSessionStatus.IN_PROGRESS) {
            throw new BusinessRuleException(
                    "A sessão informada não está em andamento."
            );
        }

        if (energyConsumedKwh == null
                || energyConsumedKwh.compareTo(
                BigDecimal.ZERO
        ) <= 0) {
            throw new BusinessRuleException(
                    "A energia consumida deve ser maior que zero."
            );
        }

        if (pricePerKwh == null
                || pricePerKwh.compareTo(
                BigDecimal.ZERO
        ) < 0) {
            throw new BusinessRuleException(
                    "O preço por kWh não pode ser negativo."
            );
        }

        BigDecimal normalizedEnergy =
                energyConsumedKwh.setScale(
                        3,
                        RoundingMode.HALF_UP
                );

        BigDecimal normalizedPrice =
                pricePerKwh.setScale(
                        4,
                        RoundingMode.HALF_UP
                );

        BigDecimal totalAmount =
                normalizedEnergy
                        .multiply(normalizedPrice)
                        .setScale(
                                2,
                                RoundingMode.HALF_UP
                        );

        session.setEndedAt(OffsetDateTime.now());
        session.setEnergyConsumedKwh(
                normalizedEnergy
        );
        session.setPricePerKwh(
                normalizedPrice
        );
        session.setTotalAmount(
                totalAmount
        );
        session.setStatus(
                ChargingSessionStatus.COMPLETED
        );

        chargerService.updateStatus(
                session.getCharger().getId(),
                ChargerStatus.AVAILABLE
        );

        return repository.save(session);
    }
}