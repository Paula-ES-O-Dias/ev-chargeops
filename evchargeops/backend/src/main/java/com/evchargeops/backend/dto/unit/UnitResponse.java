package com.evchargeops.backend.dto.unit;

import com.evchargeops.backend.model.enums.State;

import java.time.Instant;

public record UnitResponse(
        Long id,
        String name,
        String description,
        String city,
        State state,
        Boolean active,
        Instant createdAt
) {
}