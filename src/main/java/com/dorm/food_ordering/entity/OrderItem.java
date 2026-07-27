package com.dorm.food_ordering.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "order_items")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Thuộc đơn hàng nào
    @ManyToOne
    @JoinColumn(name = "order_id")
    private Order order;

    // Món ăn nào
    @ManyToOne
    @JoinColumn(name = "menu_id")
    private Menu menu;

    // Số lượng
    private Integer quantity;

    // Giá tại thời điểm đặt
    private BigDecimal price;
}