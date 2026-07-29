package com.evchargeops.backend.mapper;

import com.evchargeops.backend.dto.vehicle.CreateVehicleRequest;
import com.evchargeops.backend.dto.vehicle.VehicleResponse;
import com.evchargeops.backend.model.Vehicle;

public final class VehicleMapper {

    private VehicleMapper() {
    }

    public static Vehicle toEntity(CreateVehicleRequest request) {
        Vehicle vehicle = new Vehicle();

        vehicle.setLicensePlate(request.licensePlate());
        vehicle.setManufacturer(request.manufacturer());
        vehicle.setModel(request.model());
        vehicle.setBatteryCapacityKwh(request.batteryCapacityKwh());
        vehicle.setConnectorType(request.connectorType());

        return vehicle;
    }

    public static VehicleResponse toResponse(Vehicle vehicle) {
        return new VehicleResponse(
                vehicle.getId(),
                vehicle.getLicensePlate(),
                vehicle.getManufacturer(),
                vehicle.getModel(),
                vehicle.getBatteryCapacityKwh(),
                vehicle.getConnectorType(),
                vehicle.getActive(),
                vehicle.getOwner().getId(),
                vehicle.getOwner().getName(),
                vehicle.getCreatedAt()
        );
    }
}