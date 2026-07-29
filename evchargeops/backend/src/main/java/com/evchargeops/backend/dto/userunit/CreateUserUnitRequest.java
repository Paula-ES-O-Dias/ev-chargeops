package com.evchargeops.backend.dto.userunit;

public record CreateUserUnitRequest(
        Long userId,
        Long unitId,
        String role
) {
}