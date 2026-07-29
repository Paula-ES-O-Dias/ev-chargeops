package com.evchargeops.backend.controller;

import com.evchargeops.backend.dto.userunit.CreateUserUnitRequest;
import com.evchargeops.backend.dto.userunit.UserUnitResponse;
import com.evchargeops.backend.service.UserUnitService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/user-units")
public class UserUnitController {

    private final UserUnitService userUnitService;

    public UserUnitController(UserUnitService userUnitService) {
        this.userUnitService = userUnitService;
    }

    @PostMapping
    public ResponseEntity<UserUnitResponse> create(
            @RequestBody CreateUserUnitRequest request
    ) {
        UserUnitResponse response = userUnitService.create(
                request.userId(),
                request.unitId(),
                request.role()
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping
    public ResponseEntity<List<UserUnitResponse>> findAll() {
        return ResponseEntity.ok(
                userUnitService.findAll()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserUnitResponse> findById(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(
                userUnitService.findById(id)
        );
    }

    @GetMapping("/unit/{unitId}")
    public ResponseEntity<List<UserUnitResponse>> findByUnit(
            @PathVariable Long unitId
    ) {
        return ResponseEntity.ok(
                userUnitService.findByUnit(unitId)
        );
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<UserUnitResponse>> findByUser(
            @PathVariable Long userId
    ) {
        return ResponseEntity.ok(
                userUnitService.findByUser(userId)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<UserUnitResponse> deactivate(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(
                userUnitService.deactivate(id)
        );
    }
}