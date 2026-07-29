package com.evchargeops.backend.mapper;

import com.evchargeops.backend.dto.unit.CreateUnitRequest;
import com.evchargeops.backend.dto.unit.UnitResponse;
import com.evchargeops.backend.model.Unit;

public final class UnitMapper {

    private UnitMapper() {
    }

    public static Unit toEntity(CreateUnitRequest request) {
        Unit unit = new Unit();

        unit.setName(request.name());
        unit.setDescription(request.description());
        unit.setCity(request.city());
        unit.setState(request.state());

        return unit;
    }

    public static UnitResponse toResponse(Unit unit) {
        return new UnitResponse(
                unit.getId(),
                unit.getName(),
                unit.getDescription(),
                unit.getCity(),
                unit.getState(),
                unit.getActive(),
                unit.getCreatedAt()
        );
    }
}