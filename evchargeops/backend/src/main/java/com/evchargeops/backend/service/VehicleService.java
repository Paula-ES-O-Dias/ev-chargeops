package com.evchargeops.backend.service;

import com.evchargeops.backend.exception.DuplicateResourceException;
import com.evchargeops.backend.exception.ResourceNotFoundException;
import com.evchargeops.backend.model.User;
import com.evchargeops.backend.model.Vehicle;
import com.evchargeops.backend.repository.VehicleRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class VehicleService {

    private final VehicleRepository vehicleRepository;
    private final UserService userService;

    public VehicleService(
            VehicleRepository vehicleRepository,
            UserService userService
    ) {
        this.vehicleRepository = vehicleRepository;
        this.userService = userService;
    }

    @Transactional
    public Vehicle create(
            Vehicle vehicle,
            Long ownerId
    ) {
        String normalizedLicensePlate =
                vehicle.getLicensePlate()
                        .trim()
                        .toUpperCase();

        boolean vehicleAlreadyExists =
                vehicleRepository.existsByLicensePlateIgnoreCase(
                        normalizedLicensePlate
                );

        if (vehicleAlreadyExists) {
            throw new DuplicateResourceException(
                    "Já existe um veículo cadastrado com esta placa."
            );
        }

        User owner = userService.findById(ownerId);

        vehicle.setLicensePlate(normalizedLicensePlate);
        vehicle.setOwner(owner);
        vehicle.setActive(true);

        return vehicleRepository.save(vehicle);
    }

    @Transactional(readOnly = true)
    public List<Vehicle> findAll() {
        return vehicleRepository.findByActiveTrue();
    }

    @Transactional(readOnly = true)
    public Vehicle findById(Long id) {
        return findEntityById(id);
    }

    @Transactional(readOnly = true)
    public Vehicle findByLicensePlate(String licensePlate) {
        String normalizedLicensePlate =
                licensePlate.trim().toUpperCase();

        return vehicleRepository
                .findByLicensePlateIgnoreCase(
                        normalizedLicensePlate
                )
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Veículo não encontrado com a placa: "
                                        + normalizedLicensePlate
                        )
                );
    }

    @Transactional(readOnly = true)
    public List<Vehicle> findByOwner(Long ownerId) {
        userService.findById(ownerId);

        return vehicleRepository
                .findByOwnerIdAndActiveTrue(ownerId);
    }

    @Transactional
    public Vehicle deactivate(Long id) {
        Vehicle vehicle = findEntityById(id);

        vehicle.setActive(false);

        return vehicleRepository.save(vehicle);
    }

    @Transactional(readOnly = true)
    public Vehicle findEntityById(Long id) {
        return vehicleRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Veículo não encontrado com o ID: " + id
                        )
                );
    }
}