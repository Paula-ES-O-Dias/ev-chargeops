package com.evchargeops.backend.controller;

import com.evchargeops.backend.dto.user.CreateUserRequest;
import com.evchargeops.backend.dto.user.UserResponse;
import com.evchargeops.backend.mapper.UserMapper;
import com.evchargeops.backend.model.User;
import com.evchargeops.backend.service.UserService;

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
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse create(
            @Valid @RequestBody CreateUserRequest request
    ) {
        User user = UserMapper.toEntity(request);
        User createdUser = userService.create(user);

        return UserMapper.toResponse(createdUser);
    }

    @GetMapping
    public List<UserResponse> findAll() {
        return userService.findAll()
                .stream()
                .map(UserMapper::toResponse)
                .toList();
    }

    @GetMapping("/{id}")
    public UserResponse findById(
            @PathVariable Long id
    ) {
        User user = userService.findById(id);

        return UserMapper.toResponse(user);
    }

    @PatchMapping("/{id}/deactivate")
    public UserResponse deactivate(
            @PathVariable Long id
    ) {
        User user = userService.deactivate(id);

        return UserMapper.toResponse(user);
    }
}