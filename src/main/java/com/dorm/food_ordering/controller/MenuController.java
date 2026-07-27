package com.dorm.food_ordering.controller;

import com.dorm.food_ordering.dto.CreateMenuRequest;
import com.dorm.food_ordering.dto.MenuResponse;
import com.dorm.food_ordering.service.MenuService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import com.dorm.food_ordering.dto.UpdateMenuRequest;
import java.util.List;

@RestController
@RequestMapping("/api/menu")
public class MenuController {

    private final MenuService menuService;

    public MenuController(MenuService menuService) {
        this.menuService = menuService;
    }

    @PostMapping
    public MenuResponse createMenu(
            @Valid @RequestBody CreateMenuRequest request) {

        return menuService.createMenu(request);
    }

    @GetMapping("/my-shop")
    public List<MenuResponse> getMyMenus() {
        return menuService.getMyMenus();
    }
    @PutMapping("/{id}")
    public MenuResponse updateMenu(
            @PathVariable Long id,
            @Valid @RequestBody UpdateMenuRequest request) {

        return menuService.updateMenu(id, request);
    }
    @DeleteMapping("/{id}")
    public String deleteMenu(@PathVariable Long id) {

        menuService.deleteMenu(id);

        return "Menu deleted successfully";
    }
}