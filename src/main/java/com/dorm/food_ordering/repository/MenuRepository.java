package com.dorm.food_ordering.repository;

import com.dorm.food_ordering.entity.Menu;
import com.dorm.food_ordering.entity.Shop;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MenuRepository extends JpaRepository<Menu, Long> {

    List<Menu> findByShop(Shop shop);

    Optional<Menu> findByIdAndShop(Long id, Shop shop);

}