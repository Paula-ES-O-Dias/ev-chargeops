package com.evchargeops.backend.mapper;

import com.evchargeops.backend.dto.userunit.UserUnitResponse;
import com.evchargeops.backend.model.UserUnit;

public final class UserUnitMapper {

    private UserUnitMapper() {
    }

    public static UserUnitResponse toResponse(UserUnit userUnit) {

        return new UserUnitResponse(
                userUnit.getId(),
                userUnit.getUser().getId(),
                userUnit.getUser().getName(),
                userUnit.getUnit().getId(),
                userUnit.getUnit().getName(),
                userUnit.getRole(),
                userUnit.getActive(),
                userUnit.getJoinedAt()
        );
    }
}