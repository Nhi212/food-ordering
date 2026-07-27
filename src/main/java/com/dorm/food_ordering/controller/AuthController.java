package com.dorm.food_ordering.controller;

import com.dorm.food_ordering.dto.UserResponse;
import com.dorm.food_ordering.dto.RegisterRequest;
import com.dorm.food_ordering.entity.User;
import com.dorm.food_ordering.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.dorm.food_ordering.dto.LoginRequest;
import com.dorm.food_ordering.dto.LoginResponse;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public User register(@Valid @RequestBody RegisterRequest request) {

        return userService.register(request);

    }
    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {
        return userService.login(request);
    }
    @GetMapping("/me")
    public ResponseEntity<UserResponse> getCurrentUser() {

        return ResponseEntity.ok(userService.getCurrentUser());

    }
}
