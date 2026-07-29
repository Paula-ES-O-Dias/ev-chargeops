package com.evchargeops.backend.repository;

import com.evchargeops.backend.model.UserUnit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserUnitRepository
        extends JpaRepository<UserUnit, Long> {

    boolean existsByUserIdAndUnitIdAndActiveTrue(
            Long userId,
            Long unitId
    );

    List<UserUnit> findByUnitIdAndActiveTrue(Long unitId);

    List<UserUnit> findByUserIdAndActiveTrue(Long userId);
}