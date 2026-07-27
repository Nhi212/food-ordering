package com.dorm.food_ordering.repository;

import com.dorm.food_ordering.entity.Order;
import com.dorm.food_ordering.entity.Shop;
import com.dorm.food_ordering.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    // Đơn hàng của sinh viên
    List<Order> findByStudent(User student);

    // Đơn hàng của cửa hàng
    List<Order> findByShop(Shop shop);

}