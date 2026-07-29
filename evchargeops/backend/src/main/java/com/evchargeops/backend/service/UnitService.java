package com.evchargeops.backend.service;

import com.evchargeops.backend.exception.DuplicateResourceException;
import com.evchargeops.backend.exception.ResourceNotFoundException;
import com.evchargeops.backend.model.Unit;
import com.evchargeops.backend.repository.UnitRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UnitService {

    private final UnitRepository unitRepository;

    public UnitService(UnitRepository unitRepository) {
        this.unitRepository = unitRepository;
    }

    @Transactional
    public Unit create(Unit unit) {
        unitRepository.findByName(unit.getName())
                .ifPresent(existingUnit -> {
                    throw new DuplicateResourceException(
                            "Já existe uma unidade com esse nome."
                    );
                });

        return unitRepository.save(unit);
    }

    @Transactional(readOnly = true)
    public Unit findById(Long id) {
        return unitRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Unidade não encontrada."
                        )
                );
    }

    @Transactional(readOnly = true)
    public List<Unit> findAll() {
        return unitRepository.findAll();
    }

    @Transactional
    public Unit deactivate(Long id) {
        Unit unit = findById(id);
        unit.setActive(false);

        return unitRepository.save(unit);
    }

    @Transactional(readOnly = true)
    public Unit findEntityById(Long id) {
        return unitRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Unidade não encontrada."
                        )
                );
    }
}