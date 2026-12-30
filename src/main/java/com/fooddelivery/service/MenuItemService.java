package com.fooddelivery.service;

import com.fooddelivery.exception.*;

import com.fooddelivery.model.MenuItem;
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

    public List<MenuItem> getAvailableMenuItems() {
        return menuItemRepository.findAll()
                .stream()
                .filter(MenuItem::isAvailable)
                .toList();
    }
}