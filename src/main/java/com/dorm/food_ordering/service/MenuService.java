package com.dorm.food_ordering.service;

import com.dorm.food_ordering.dto.CreateMenuRequest;
import com.dorm.food_ordering.dto.MenuResponse;
import com.dorm.food_ordering.entity.Menu;
import com.dorm.food_ordering.entity.Shop;
import com.dorm.food_ordering.entity.User;
import com.dorm.food_ordering.repository.MenuRepository;
import com.dorm.food_ordering.repository.ShopRepository;
import com.dorm.food_ordering.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import com.dorm.food_ordering.dto.UpdateMenuRequest;
import java.util.List;

@Service
public class MenuService {

    private final MenuRepository menuRepository;
    private final ShopRepository shopRepository;
    private final UserRepository userRepository;

    public MenuService(
            MenuRepository menuRepository,
            ShopRepository shopRepository,
            UserRepository userRepository
    ) {
        this.menuRepository = menuRepository;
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

    public MenuResponse createMenu(CreateMenuRequest request) {

        User owner = getCurrentUser();

        Shop shop = shopRepository.findByOwner(owner)
                .orElseThrow(() -> new RuntimeException("Shop not found"));

        Menu menu = Menu.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .image(request.getImage())
                .available(true)
                .shop(shop)
                .build();

        Menu saved = menuRepository.save(menu);

        return MenuResponse.builder()
                .id(saved.getId())
                .name(saved.getName())
                .description(saved.getDescription())
                .price(saved.getPrice())
                .image(saved.getImage())
                .available(saved.getAvailable())
                .shopId(shop.getId())
                .build();
    }

    public List<MenuResponse> getMyMenus() {

        User owner = getCurrentUser();

        Shop shop = shopRepository.findByOwner(owner)
                .orElseThrow(() -> new RuntimeException("Shop not found"));

        return menuRepository.findByShop(shop)
                .stream()
                .map(menu -> MenuResponse.builder()
                        .id(menu.getId())
                        .name(menu.getName())
                        .description(menu.getDescription())
                        .price(menu.getPrice())
                        .image(menu.getImage())
                        .available(menu.getAvailable())
                        .shopId(shop.getId())
                        .build())
                .toList();
    }
    public MenuResponse updateMenu(Long menuId, UpdateMenuRequest request) {

        User owner = getCurrentUser();

        Shop shop = shopRepository.findByOwner(owner)
                .orElseThrow(() -> new RuntimeException("Shop not found"));

        Menu menu = menuRepository.findByIdAndShop(menuId, shop)
                .orElseThrow(() -> new RuntimeException("Menu not found"));

        menu.setName(request.getName());
        menu.setDescription(request.getDescription());
        menu.setPrice(request.getPrice());
        menu.setImage(request.getImage());
        menu.setAvailable(request.getAvailable());

        Menu saved = menuRepository.save(menu);

        return MenuResponse.builder()
                .id(saved.getId())
                .name(saved.getName())
                .description(saved.getDescription())
                .price(saved.getPrice())
                .image(saved.getImage())
                .available(saved.getAvailable())
                .shopId(shop.getId())
                .build();
    }
    public void deleteMenu(Long menuId) {

        User owner = getCurrentUser();

        Shop shop = shopRepository.findByOwner(owner)
                .orElseThrow(() -> new RuntimeException("Shop not found"));

        Menu menu = menuRepository.findByIdAndShop(menuId, shop)
                .orElseThrow(() -> new RuntimeException("Menu not found"));

        menuRepository.delete(menu);
    }
}