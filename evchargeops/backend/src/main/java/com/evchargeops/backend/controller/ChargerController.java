package com.evchargeops.backend.controller;

import com.evchargeops.backend.dto.charger.ChargerResponse;
import com.evchargeops.backend.dto.charger.CreateChargerRequest;
import com.evchargeops.backend.mapper.ChargerMapper;
import com.evchargeops.backend.model.Charger;
import com.evchargeops.backend.model.ChargerStatus;
import com.evchargeops.backend.service.ChargerService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/chargers")
public class ChargerController {

    private final ChargerService chargerService;

    public ChargerController(ChargerService chargerService) {
        this.chargerService = chargerService;
    }

    @PostMapping
    public ResponseEntity<ChargerResponse> create(
            @Valid @RequestBody CreateChargerRequest request
    ) {
        Charger charger =
                ChargerMapper.toEntity(request);

        Charger createdCharger =
                chargerService.create(
                        charger,
                        request.unitId()
                );

        ChargerResponse response =
                ChargerMapper.toResponse(createdCharger);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping
    public ResponseEntity<List<ChargerResponse>> findAll() {
        List<ChargerResponse> response =
                chargerService
                        .findAll()
                        .stream()
                        .map(ChargerMapper::toResponse)
                        .toList();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ChargerResponse> findById(
            @PathVariable Long id
    ) {
        Charger charger =
                chargerService.findById(id);

        return ResponseEntity.ok(
                ChargerMapper.toResponse(charger)
        );
    }

    @GetMapping("/code")
    public ResponseEntity<ChargerResponse> findByCode(
            @RequestParam String code
    ) {
        Charger charger =
                chargerService.findByCode(code);

        return ResponseEntity.ok(
                ChargerMapper.toResponse(charger)
        );
    }

    @GetMapping("/unit/{unitId}")
    public ResponseEntity<List<ChargerResponse>> findByUnit(
            @PathVariable Long unitId
    ) {
        List<ChargerResponse> response =
                chargerService
                        .findByUnit(unitId)
                        .stream()
                        .map(ChargerMapper::toResponse)
                        .toList();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/status")
    public ResponseEntity<List<ChargerResponse>> findByStatus(
            @RequestParam ChargerStatus status
    ) {
        List<ChargerResponse> response =
                chargerService
                        .findByStatus(status)
                        .stream()
                        .map(ChargerMapper::toResponse)
                        .toList();

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ChargerResponse> deactivate(
            @PathVariable Long id
    ) {
        Charger deactivatedCharger =
                chargerService.deactivate(id);

        return ResponseEntity.ok(
                ChargerMapper.toResponse(
                        deactivatedCharger
                )
        );
    }
}