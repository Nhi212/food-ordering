package com.dorm.food_ordering.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Sinh viên đặt đơn
    @ManyToOne
    @JoinColumn(name = "student_id")
    private User student;

    // Cửa hàng nhận đơn
    @ManyToOne
    @JoinColumn(name = "shop_id")
    private Shop shop;

    // Tổng tiền
    private BigDecimal totalPrice;

    // Trạng thái đơn
    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    // Thời gian tạo
    private LocalDateTime createdAt;
    @OneToMany(
            mappedBy = "order",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<OrderItem> items = new ArrayList<>();

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();

        if (status == null) {
            status = OrderStatus.PENDING;
        }
    }

}