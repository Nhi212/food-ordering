package com.dorm.food_ordering.repository;

import com.dorm.food_ordering.entity.Shop;
import com.dorm.food_ordering.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ShopRepository extends JpaRepository<Shop, Long> {

    Optional<Shop> findByOwner(User owner);

    boolean existsByOwner(User owner);
}