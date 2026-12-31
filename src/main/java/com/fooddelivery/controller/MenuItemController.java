package com.fooddelivery.controller;

import io.swagger.v3.oas.annotations.Operation;
import com.fooddelivery.dto.MenuItemRequest;
import com.fooddelivery.enums.ItemCategory;
import com.fooddelivery.model.*;
import com.fooddelivery.service.MenuItemService;
import com.fooddelivery.service.RestaurantService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.math.BigDecimal;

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
    @Operation(summary = "Create a menu item")
    @ResponseStatus(HttpStatus.CREATED)
    public MenuItem create(@Valid @RequestBody MenuItemRequest request) {
        return menuItemService.createMenuItem(toEntity(request));
    }

    @GetMapping
    @Operation(summary = "List all menu items")
    public List<MenuItem> getAll() {
        return menuItemService.getAllMenuItems();
    }

    @GetMapping("/available")
    @Operation(summary = "List available menu items")
    public List<MenuItem> getAvailable() {
        return menuItemService.getAvailableMenuItems();
    }

    /**
     * Example: /api/menu-items/search?name=rice&category=FOOD&minPrice=200&availableOnly=true
     */
    @GetMapping("/search")
    @Operation(summary = "Search menu items with filters")
    public List<MenuItem> search(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) ItemCategory category,
            @RequestParam(required = false) Long restaurantId,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice,
            @RequestParam(required = false, defaultValue = "false") boolean availableOnly) {

        return menuItemService.searchMenuItems(
                name, category, restaurantId, minPrice, maxPrice, availableOnly);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get one menu item by ID")
    public MenuItem getById(@PathVariable String id) {
        return menuItemService.getMenuItemById(id);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a menu item")
    public MenuItem update(@PathVariable String id,
                           @Valid @RequestBody MenuItemRequest request) {
        return menuItemService.updateMenuItem(id, toEntity(request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a menu item")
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