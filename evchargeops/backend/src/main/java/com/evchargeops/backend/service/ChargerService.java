package com.evchargeops.backend.service;

import com.evchargeops.backend.exception.DuplicateResourceException;
import com.evchargeops.backend.exception.ResourceNotFoundException;
import com.evchargeops.backend.model.Charger;
import com.evchargeops.backend.model.ChargerStatus;
import com.evchargeops.backend.model.Unit;
import com.evchargeops.backend.repository.ChargerRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ChargerService {

    private final ChargerRepository chargerRepository;
    private final UnitService unitService;

    public ChargerService(
            ChargerRepository chargerRepository,
            UnitService unitService
    ) {
        this.chargerRepository = chargerRepository;
        this.unitService = unitService;
    }

    @Transactional
    public Charger create(
            Charger charger,
            Long unitId
    ) {
        String normalizedCode = charger
                .getCode()
                .trim()
                .toUpperCase();

        boolean chargerAlreadyExists =
                chargerRepository.existsByCodeIgnoreCase(
                        normalizedCode
                );

        if (chargerAlreadyExists) {
            throw new DuplicateResourceException(
                    "Já existe um carregador cadastrado com este código."
            );
        }

        Unit unit = unitService.findById(unitId);

        charger.setCode(normalizedCode);
        charger.setUnit(unit);
        charger.setActive(true);

        if (charger.getStatus() == null) {
            charger.setStatus(ChargerStatus.AVAILABLE);
        }

        return chargerRepository.save(charger);
    }

    @Transactional(readOnly = true)
    public List<Charger> findAll() {
        return chargerRepository.findByActiveTrue();
    }

    @Transactional(readOnly = true)
    public Charger findById(Long id) {
        return findEntityById(id);
    }

    @Transactional(readOnly = true)
    public Charger findByCode(String code) {
        String normalizedCode = code
                .trim()
                .toUpperCase();

        return chargerRepository
                .findByCodeIgnoreCase(normalizedCode)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Carregador não encontrado com o código: "
                                        + normalizedCode
                        )
                );
    }

    @Transactional(readOnly = true)
    public List<Charger> findByUnit(Long unitId) {
        unitService.findById(unitId);

        return chargerRepository
                .findByUnitIdAndActiveTrue(unitId);
    }

    @Transactional(readOnly = true)
    public List<Charger> findByStatus(
            ChargerStatus status
    ) {
        return chargerRepository
                .findByStatusAndActiveTrue(status);
    }

    @Transactional
    public Charger deactivate(Long id) {
        Charger charger = findEntityById(id);

        charger.setActive(false);

        return chargerRepository.save(charger);
    }

    @Transactional
    public Charger updateStatus(
            Long chargerId,
            ChargerStatus status
    ) {
        Charger charger = findEntityById(chargerId);

        charger.setStatus(status);

        return chargerRepository.save(charger);
    }

    @Transactional(readOnly = true)
    public Charger findEntityById(Long id) {
        return chargerRepository
                .findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Carregador não encontrado com o ID: "
                                        + id
                        )
                );
    }
}