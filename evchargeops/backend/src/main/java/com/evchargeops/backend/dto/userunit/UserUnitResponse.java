package com.evchargeops.backend.dto.userunit;

import java.time.OffsetDateTime;

public record UserUnitResponse(
        Long id,
        Long userId,
        String userName,
        Long unitId,
        String unitName,
        String role,
        Boolean active,
        OffsetDateTime joinedAt
) {
}