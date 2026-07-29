package com.evchargeops.backend.repository;

import com.evchargeops.backend.model.ChargerStatus;

import com.evchargeops.backend.model.Charger;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ChargerRepository extends JpaRepository<Charger, Long> {

    Optional<Charger> findByCodeIgnoreCase(String code);

    boolean existsByCodeIgnoreCase(String code);

    List<Charger> findByActiveTrue();

    List<Charger> findByUnitIdAndActiveTrue(Long unitId);

    List<Charger> findByStatusAndActiveTrue(ChargerStatus status);
}