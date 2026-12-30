package com.fooddelivery.controller;

import com.fooddelivery.dto.MenuItemRequest;
import com.fooddelivery.model.*;
import com.fooddelivery.service.MenuItemService;
import com.fooddelivery.service.RestaurantService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/menu-items")
public class MenuItemController {

    private final MenuItemService menuItemService;
    private final RestaurantService restaurantService;

    public MenuItemController(MenuItemService menuItemService,
                              RestaurantService restaurantService) {
        this.menuItemService = menuItemService;
        this.restaurantService = restaurantService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MenuItem create(@Valid @RequestBody MenuItemRequest request) {
        return menuItemService.createMenuItem(toEntity(request));
    }

    @GetMapping
    public List<MenuItem> getAll() {
        return menuItemService.getAllMenuItems();
    }

    @GetMapping("/available")
    public List<MenuItem> getAvailable() {
        return menuItemService.getAvailableMenuItems();
    }

    @GetMapping("/{id}")
    public MenuItem getById(@PathVariable String id) {
        return menuItemService.getMenuItemById(id);
    }

    @PutMapping("/{id}")
    public MenuItem update(@PathVariable String id,
                           @Valid @RequestBody MenuItemRequest request) {
        return menuItemService.updateMenuItem(id, toEntity(request));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id) {
        menuItemService.deleteMenuItem(id);
    }

    // Polymorphism: creates the correct MenuItem subclass
    private MenuItem toEntity(MenuItemRequest r) {
        Restaurant restaurant = restaurantService.getRestaurantById(r.restaurantId());

        return switch (r.itemCategory()) {
            case FOOD -> new FoodItem(r.itemId(), r.itemName(),
                    r.itemPrice(), r.available(), restaurant);
            case DRINK -> new DrinkItem(r.itemId(), r.itemName(),
                    r.itemPrice(), r.available(), restaurant);
            case DESSERT -> new DessertItem(r.itemId(), r.itemName(),
                    r.itemPrice(), r.available(), restaurant);
        };
    }
}