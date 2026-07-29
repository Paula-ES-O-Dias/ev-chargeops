package com.evchargeops.backend.service;

import com.evchargeops.backend.dto.userunit.UserUnitResponse;
import com.evchargeops.backend.exception.DuplicateResourceException;
import com.evchargeops.backend.exception.ResourceNotFoundException;
import com.evchargeops.backend.mapper.UserUnitMapper;
import com.evchargeops.backend.model.Unit;
import com.evchargeops.backend.model.User;
import com.evchargeops.backend.model.UserUnit;
import com.evchargeops.backend.repository.UserUnitRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserUnitService {

    private final UserUnitRepository userUnitRepository;
    private final UserService userService;
    private final UnitService unitService;

    public UserUnitService(
            UserUnitRepository userUnitRepository,
            UserService userService,
            UnitService unitService
    ) {
        this.userUnitRepository = userUnitRepository;
        this.userService = userService;
        this.unitService = unitService;
    }

    @Transactional
    public UserUnitResponse create(
            Long userId,
            Long unitId,
            String role
    ) {
        User user = userService.findById(userId);
        Unit unit = unitService.findById(unitId);

        boolean activeRelationshipExists =
                userUnitRepository
                        .existsByUserIdAndUnitIdAndActiveTrue(
                                userId,
                                unitId
                        );

        if (activeRelationshipExists) {
            throw new DuplicateResourceException(
                    "O usuário já está vinculado a esta unidade."
            );
        }

        UserUnit userUnit = new UserUnit();

        userUnit.setUser(user);
        userUnit.setUnit(unit);
        userUnit.setRole(role);
        userUnit.setActive(true);

        UserUnit savedUserUnit =
                userUnitRepository.save(userUnit);

        return UserUnitMapper.toResponse(savedUserUnit);
    }

    @Transactional(readOnly = true)
    public List<UserUnitResponse> findAll() {
        return userUnitRepository
                .findAll()
                .stream()
                .map(UserUnitMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public UserUnitResponse findById(Long id) {
        UserUnit userUnit = userUnitRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Vínculo entre usuário e unidade não encontrado."
                        )
                );

        return UserUnitMapper.toResponse(userUnit);
    }

    @Transactional(readOnly = true)
    public List<UserUnitResponse> findByUnit(Long unitId) {
        unitService.findById(unitId);

        return userUnitRepository
                .findByUnitIdAndActiveTrue(unitId)
                .stream()
                .map(UserUnitMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<UserUnitResponse> findByUser(Long userId) {
        userService.findById(userId);

        return userUnitRepository
                .findByUserIdAndActiveTrue(userId)
                .stream()
                .map(UserUnitMapper::toResponse)
                .toList();
    }

    @Transactional
    public UserUnitResponse deactivate(Long id) {
        UserUnit userUnit = userUnitRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Vínculo entre usuário e unidade não encontrado."
                        )
                );

        userUnit.setActive(false);

        UserUnit updatedUserUnit =
                userUnitRepository.save(userUnit);

        return UserUnitMapper.toResponse(updatedUserUnit);
    }
}