package com.fooddelivery.service;

import com.fooddelivery.entity.MenuItem;
import com.fooddelivery.repository.MenuItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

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
            throw new IllegalStateException("Menu item ID already exists");
        }

        return menuItemRepository.save(menuItem);
    }

    public List<MenuItem> getAllMenuItems() {
        return menuItemRepository.findAll();
    }

    public MenuItem getMenuItemById(String itemId) {

        return menuItemRepository.findById(itemId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Menu item not found"));
    }

    public MenuItem updateMenuItem(
            String itemId,
            MenuItem updatedItem) {

        if (updatedItem == null) {
            throw new IllegalArgumentException("Menu item cannot be null");
        }

        MenuItem existing = getMenuItemById(itemId);

        if (!existing.getRestaurant().getRestaurantId()
                .equals(updatedItem.getRestaurant().getRestaurantId())) {
            throw new IllegalArgumentException(
                    "Cannot change menu item's restaurant");
        }

        if (existing.getItemCategory() != updatedItem.getItemCategory()) {
            throw new IllegalArgumentException(
                    "Cannot change menu item's category");
        }

        existing.setItemName(updatedItem.getItemName());
        existing.setItemPrice(updatedItem.getItemPrice());
        existing.setAvailable(updatedItem.isAvailable());

        return menuItemRepository.save(existing);
    }

    public void deleteMenuItem(String itemId) {

        if (!menuItemRepository.deleteById(itemId)) {
            throw new IllegalArgumentException("Menu item not found");
        }
    }

    public List<MenuItem> getAvailableMenuItems() {

        return menuItemRepository.findAll()
                .stream()
                .filter(MenuItem::isAvailable)
                .toList();
    }
}