package com.dorm.food_ordering.service;

import com.dorm.food_ordering.dto.CreateOrderItemRequest;
import com.dorm.food_ordering.dto.CreateOrderRequest;
import com.dorm.food_ordering.dto.OrderResponse;
import com.dorm.food_ordering.entity.*;
import com.dorm.food_ordering.repository.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final MenuRepository menuRepository;
    private final UserRepository userRepository;
    private final ShopRepository shopRepository;

    public OrderService(
            OrderRepository orderRepository,
            OrderItemRepository orderItemRepository,
            MenuRepository menuRepository,
            UserRepository userRepository,
            ShopRepository shopRepository
    ) {
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.menuRepository = menuRepository;
        this.userRepository = userRepository;
        this.shopRepository = shopRepository;
    }

    private User getCurrentUser() {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public OrderResponse createOrder(CreateOrderRequest request) {

        System.out.println("OrderService createOrder()");

        User student = getCurrentUser();

        List<Menu> menus = new ArrayList<>();

        for (CreateOrderItemRequest item : request.getItems()) {

            Menu menu = menuRepository.findById(item.getMenuId())
                    .orElseThrow(() -> new RuntimeException("Menu not found"));

            menus.add(menu);
        }

        Shop shop = menus.get(0).getShop();   // dùng get(0) để tương thích Java 17

        for (Menu menu : menus) {

            if (!menu.getShop().getId().equals(shop.getId())) {
                throw new RuntimeException(
                        "All menu items must belong to the same shop"
                );
            }
        }

        BigDecimal totalPrice = BigDecimal.ZERO;

        for (CreateOrderItemRequest item : request.getItems()) {

            Menu menu = menuRepository.findById(item.getMenuId())
                    .orElseThrow(() -> new RuntimeException("Menu not found"));

            totalPrice = totalPrice.add(
                    menu.getPrice().multiply(
                            BigDecimal.valueOf(item.getQuantity())
                    )
            );
        }

        Order order = Order.builder()
                .student(student)
                .shop(shop)
                .totalPrice(totalPrice)
                .status(OrderStatus.PENDING)
                .build();

        order = orderRepository.save(order);

        for (CreateOrderItemRequest item : request.getItems()) {

            System.out.println("===== DEBUG =====");
            System.out.println("Menu ID nhận được: " + item.getMenuId());

            Menu menu = menuRepository.findById(item.getMenuId())
                    .orElseThrow(() -> new RuntimeException("Menu not found"));

            System.out.println("Đã tìm thấy menu: " + menu.getName());

            OrderItem orderItem = OrderItem.builder()
                    .order(order)
                    .menu(menu)
                    .quantity(item.getQuantity())
                    .price(menu.getPrice())
                    .build();

            orderItemRepository.save(orderItem);
        }

        return OrderResponse.builder()
                .id(order.getId())
                .totalPrice(order.getTotalPrice())
                .status(order.getStatus())
                .createdAt(order.getCreatedAt())
                .build();
    }

    public List<OrderResponse> getMyOrders() {

        User student = getCurrentUser();

        return orderRepository.findByStudent(student)
                .stream()
                .map(order -> OrderResponse.builder()
                        .id(order.getId())
                        .totalPrice(order.getTotalPrice())
                        .status(order.getStatus())
                        .createdAt(order.getCreatedAt())
                        .build())
                .toList();
    }
    public List<OrderResponse> getShopOrders() {

        User owner = getCurrentUser();

        Shop shop = shopRepository.findByOwner(owner)
                .orElseThrow(() -> new RuntimeException("Shop not found"));

        return orderRepository.findByShop(shop)
                .stream()
                .map(order -> OrderResponse.builder()
                        .id(order.getId())
                        .totalPrice(order.getTotalPrice())
                        .status(order.getStatus())
                        .createdAt(order.getCreatedAt())
                        .build())
                .toList();
    }
}