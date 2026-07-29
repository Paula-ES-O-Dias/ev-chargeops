package com.evchargeops.backend.controller;

import com.evchargeops.backend.dto.unit.CreateUnitRequest;
import com.evchargeops.backend.dto.unit.UnitResponse;
import com.evchargeops.backend.mapper.UnitMapper;
import com.evchargeops.backend.model.Unit;
import com.evchargeops.backend.service.UnitService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/units")
public class UnitController {

    private final UnitService unitService;

    public UnitController(UnitService unitService) {
        this.unitService = unitService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UnitResponse create(
            @Valid @RequestBody CreateUnitRequest request
    ) {
        Unit unit = UnitMapper.toEntity(request);
        Unit createdUnit = unitService.create(unit);

        return UnitMapper.toResponse(createdUnit);
    }

    @GetMapping
    public List<UnitResponse> findAll() {
        return unitService.findAll()
                .stream()
                .map(UnitMapper::toResponse)
                .toList();
    }

    @GetMapping("/{id}")
    public UnitResponse findById(
            @PathVariable Long id
    ) {
        Unit unit = unitService.findById(id);

        return UnitMapper.toResponse(unit);
    }

    @PatchMapping("/{id}/deactivate")
    public UnitResponse deactivate(
            @PathVariable Long id
    ) {
        Unit unit = unitService.deactivate(id);

        return UnitMapper.toResponse(unit);
    }
}