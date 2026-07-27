package com.dorm.food_ordering.service;

import com.dorm.food_ordering.dto.CreateShopRequest;
import com.dorm.food_ordering.entity.Shop;
import com.dorm.food_ordering.entity.User;
import com.dorm.food_ordering.repository.ShopRepository;
import com.dorm.food_ordering.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import com.dorm.food_ordering.dto.ShopResponse;

@Service
public class ShopService {

    private final ShopRepository shopRepository;
    private final UserRepository userRepository;
    public ShopResponse getMyShop() {

        User owner = getCurrentUser();

        Shop shop = shopRepository.findByOwner(owner)
                .orElseThrow(() -> new RuntimeException("Shop not found"));

        return ShopResponse.builder()
                .id(shop.getId())
                .name(shop.getName())
                .description(shop.getDescription())
                .address(shop.getAddress())
                .phone(shop.getPhone())
                .logo(shop.getLogo())
                .active(shop.getActive())
                .ownerEmail(owner.getEmail())
                .build();
    }
    public ShopService(
            ShopRepository shopRepository,
            UserRepository userRepository) {

        this.shopRepository = shopRepository;
        this.userRepository = userRepository;
    }
    private User getCurrentUser() {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
    public ShopResponse createShop(CreateShopRequest request) {

        User owner = getCurrentUser();

        boolean isShop = owner.getRoles()
                .stream()
                .anyMatch(role -> role.getName().equals("ROLE_SHOP_OWNER"));

        if (!isShop) {
            throw new RuntimeException("Only SHOP accounts can create a shop");
        }

        if (shopRepository.existsByOwner(owner)) {
            throw new RuntimeException("You already have a shop");
        }

        Shop shop = Shop.builder()
                .name(request.getName())
                .description(request.getDescription())
                .address(request.getAddress())
                .phone(request.getPhone())
                .owner(owner)
                .active(true)
                .build();

        Shop saved = shopRepository.save(shop);

        return ShopResponse.builder()
                .id(saved.getId())
                .name(saved.getName())
                .description(saved.getDescription())
                .address(saved.getAddress())
                .phone(saved.getPhone())
                .logo(saved.getLogo())
                .active(saved.getActive())
                .ownerEmail(saved.getOwner().getEmail())
                .build();
    }
}