package com.dorm.food_ordering.controller;

import com.dorm.food_ordering.dto.CreateOrderRequest;
import com.dorm.food_ordering.dto.OrderResponse;
import com.dorm.food_ordering.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public OrderResponse createOrder(
            @Valid @RequestBody CreateOrderRequest request) {

        return orderService.createOrder(request);

    }
    @GetMapping("/my")
    public List<OrderResponse> getMyOrders() {
        return orderService.getMyOrders();
    }
    @GetMapping("/shop")
    public List<OrderResponse> getShopOrders() {
        return orderService.getShopOrders();
    }
}