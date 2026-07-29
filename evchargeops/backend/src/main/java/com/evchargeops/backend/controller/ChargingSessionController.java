package com.evchargeops.backend.controller;

import com.evchargeops.backend.dto.chargingsession.ChargingSessionResponse;
import com.evchargeops.backend.dto.chargingsession.CreateChargingSessionRequest;
import com.evchargeops.backend.dto.chargingsession.FinishChargingSessionRequest;
import com.evchargeops.backend.mapper.ChargingSessionMapper;
import com.evchargeops.backend.model.ChargingSession;
import com.evchargeops.backend.service.ChargingSessionService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/charging-sessions")
@Validated
public class ChargingSessionController {

    private final ChargingSessionService chargingSessionService;

    public ChargingSessionController(
            ChargingSessionService chargingSessionService
    ) {
        this.chargingSessionService = chargingSessionService;
    }

    @PostMapping
    public ResponseEntity<ChargingSessionResponse> create(
            @Valid @RequestBody CreateChargingSessionRequest request
    ) {

        ChargingSession session =
                chargingSessionService.create(
                        request.userId(),
                        request.vehicleId(),
                        request.chargerId()
                );

        ChargingSessionResponse response =
                ChargingSessionMapper.toResponse(session);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @PutMapping("/{id}/finish")
    public ResponseEntity<ChargingSessionResponse> finish(
            @PathVariable
            @Positive(message = "O ID da sessão deve ser maior que zero.")
            Long id,

            @Valid
            @RequestBody
            FinishChargingSessionRequest request
    ) {

        ChargingSession session =
                chargingSessionService.finish(
                        id,
                        request.energyConsumedKwh(),
                        request.pricePerKwh()
                );

        ChargingSessionResponse response =
                ChargingSessionMapper.toResponse(session);

        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<ChargingSessionResponse>> findAll() {

        List<ChargingSessionResponse> response =
                chargingSessionService
                        .findAll()
                        .stream()
                        .map(ChargingSessionMapper::toResponse)
                        .toList();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ChargingSessionResponse> findById(
            @PathVariable
            @Positive(message = "O ID da sessão deve ser maior que zero.")
            Long id
    ) {

        ChargingSession session =
                chargingSessionService.findById(id);

        return ResponseEntity.ok(
                ChargingSessionMapper.toResponse(session)
        );
    }
}