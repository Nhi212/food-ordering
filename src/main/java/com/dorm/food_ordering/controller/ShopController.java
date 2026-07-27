package com.dorm.food_ordering.controller;

import com.dorm.food_ordering.dto.CreateShopRequest;
import com.dorm.food_ordering.entity.Shop;
import com.dorm.food_ordering.service.ShopService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import com.dorm.food_ordering.dto.ShopResponse;
@RestController
@RequestMapping("/api/shop")
public class ShopController {

    private final ShopService shopService;

    public ShopController(ShopService shopService) {
        this.shopService = shopService;
    }

    @GetMapping("/dashboard")
    public String dashboard() {
        return "Shop dashboard";
    }

    @PostMapping
    public ShopResponse createShop(
            @Valid @RequestBody CreateShopRequest request) {

        return shopService.createShop(request);
    }

    @GetMapping("/me")
    public ShopResponse getMyShop() {
        return shopService.getMyShop();
    }
}