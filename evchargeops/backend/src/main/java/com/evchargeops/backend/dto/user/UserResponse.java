package com.evchargeops.backend.dto.user;

import com.evchargeops.backend.model.enums.Role;

import java.time.OffsetDateTime;

public record UserResponse(

        Long id,

        String name,

        String email,

        Role role,

        Boolean active,

        OffsetDateTime createdAt

) {
}