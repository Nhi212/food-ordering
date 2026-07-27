package com.dorm.food_ordering.dto;

import com.dorm.food_ordering.entity.OrderStatus;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class OrderResponse {

    private Long id;

    private BigDecimal totalPrice;

    private OrderStatus status;

    private LocalDateTime createdAt;

}