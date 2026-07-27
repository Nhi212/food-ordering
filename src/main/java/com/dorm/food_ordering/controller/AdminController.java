package com.dorm.food_ordering.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @GetMapping("/users")
    public String users() {
        return "Admin users";
    }
}