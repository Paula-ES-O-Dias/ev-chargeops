package com.evchargeops.backend.repository;

import com.evchargeops.backend.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    Optional<Vehicle> findByLicensePlateIgnoreCase(String licensePlate);

    boolean existsByLicensePlateIgnoreCase(String licensePlate);

    List<Vehicle> findByOwnerIdAndActiveTrue(Long ownerId);

    List<Vehicle> findByActiveTrue();
}