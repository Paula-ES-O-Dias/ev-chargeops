package com.evchargeops.backend.controller;

import com.evchargeops.backend.dto.vehicle.CreateVehicleRequest;
import com.evchargeops.backend.dto.vehicle.VehicleResponse;
import com.evchargeops.backend.mapper.VehicleMapper;
import com.evchargeops.backend.model.Vehicle;
import com.evchargeops.backend.service.VehicleService;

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
@RequestMapping("/api/vehicles")
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @PostMapping
    public ResponseEntity<VehicleResponse> create(
            @Valid @RequestBody CreateVehicleRequest request
    ) {
        Vehicle vehicle = VehicleMapper.toEntity(request);

        Vehicle createdVehicle = vehicleService.create(
                vehicle,
                request.ownerId()
        );

        VehicleResponse response =
                VehicleMapper.toResponse(createdVehicle);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping
    public ResponseEntity<List<VehicleResponse>> findAll() {
        List<VehicleResponse> response = vehicleService.findAll()
                .stream()
                .map(VehicleMapper::toResponse)
                .toList();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<VehicleResponse> findById(
            @PathVariable Long id
    ) {
        Vehicle vehicle = vehicleService.findById(id);

        return ResponseEntity.ok(
                VehicleMapper.toResponse(vehicle)
        );
    }

    @GetMapping("/plate")
    public ResponseEntity<VehicleResponse> findByLicensePlate(
            @RequestParam String licensePlate
    ) {
        Vehicle vehicle =
                vehicleService.findByLicensePlate(licensePlate);

        return ResponseEntity.ok(
                VehicleMapper.toResponse(vehicle)
        );
    }

    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<List<VehicleResponse>> findByOwner(
            @PathVariable Long ownerId
    ) {
        List<VehicleResponse> response =
                vehicleService.findByOwner(ownerId)
                        .stream()
                        .map(VehicleMapper::toResponse)
                        .toList();

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<VehicleResponse> deactivate(
            @PathVariable Long id
    ) {
        Vehicle vehicle = vehicleService.deactivate(id);

        return ResponseEntity.ok(
                VehicleMapper.toResponse(vehicle)
        );
    }
}