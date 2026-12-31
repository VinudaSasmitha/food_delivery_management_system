package com.fooddelivery.service;

import com.fooddelivery.exception.*;

import com.fooddelivery.model.MenuItem;
import com.fooddelivery.enums.ItemCategory;
import com.fooddelivery.repository.MenuItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.math.BigDecimal;
import java.util.Locale;

@Service
public class MenuItemService {

    private final MenuItemRepository menuItemRepository;

    public MenuItemService(MenuItemRepository menuItemRepository) {
        this.menuItemRepository = menuItemRepository;
    }

    public MenuItem createMenuItem(MenuItem menuItem) {
        if (menuItem == null) {
            throw new IllegalArgumentException("Menu item cannot be null");
        }

        if (menuItemRepository.existsById(menuItem.getItemId())) {
            throw new DuplicateResourceException("Menu item ID already exists");
        }

        return menuItemRepository.save(menuItem);
    }

    public List<MenuItem> getAllMenuItems() {
        return menuItemRepository.findAll();
    }

    public MenuItem getMenuItemById(String itemId) {
        return menuItemRepository.findById(itemId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Menu item not found"));
    }

    public MenuItem updateMenuItem(String itemId, MenuItem updatedItem) {
        MenuItem existing = getMenuItemById(itemId);

        if (updatedItem == null) {
            throw new IllegalArgumentException("Menu item cannot be null");
        }

        if (!existing.getRestaurant().getRestaurantId()
                .equals(updatedItem.getRestaurant().getRestaurantId())
                || existing.getItemCategory() != updatedItem.getItemCategory()) {
            throw new IllegalArgumentException(
                    "Cannot change a menu item's restaurant or category");
        }

        existing.setItemName(updatedItem.getItemName());
        existing.setItemPrice(updatedItem.getItemPrice());
        existing.setAvailable(updatedItem.isAvailable());

        return menuItemRepository.save(existing);
    }

    public void deleteMenuItem(String itemId) {
        if (!menuItemRepository.deleteById(itemId)) {
            throw new ResourceNotFoundException("Menu item not found");
        }
    }

    /**
     * Searches menu items using any combination of the supplied filters.
     * A null filter is ignored.
     */
    public List<MenuItem> searchMenuItems(
            String name,
            ItemCategory category,
            Long restaurantId,
            BigDecimal minPrice,
            BigDecimal maxPrice,
            Boolean availableOnly) {

        if (restaurantId != null && restaurantId <= 0) {
            throw new IllegalArgumentException("Restaurant ID must be positive");
        }
        if (minPrice != null && minPrice.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Minimum price cannot be negative");
        }
        if (maxPrice != null && maxPrice.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Maximum price cannot be negative");
        }
        if (minPrice != null && maxPrice != null
                && minPrice.compareTo(maxPrice) > 0) {
            throw new IllegalArgumentException(
                    "Minimum price cannot be greater than maximum price");
        }

        String searchText = name == null ? null : name.trim().toLowerCase(Locale.ROOT);

        return menuItemRepository.findAll().stream()
                .filter(item -> searchText == null || searchText.isEmpty()
                        || item.getItemName().toLowerCase(Locale.ROOT).contains(searchText))
                .filter(item -> category == null || item.getItemCategory() == category)
                .filter(item -> restaurantId == null
                        || item.getRestaurant().getRestaurantId().equals(restaurantId))
                .filter(item -> minPrice == null
                        || item.getItemPrice().compareTo(minPrice) >= 0)
                .filter(item -> maxPrice == null
                        || item.getItemPrice().compareTo(maxPrice) <= 0)
                .filter(item -> !Boolean.TRUE.equals(availableOnly) || item.isAvailable())
                .toList();
    }

    public List<MenuItem> getAvailableMenuItems() {
        return menuItemRepository.findAll()
                .stream()
                .filter(MenuItem::isAvailable)
                .toList();
    }
}