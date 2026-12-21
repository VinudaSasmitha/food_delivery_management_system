
package com.fooddelivery.repository;

import com.fooddelivery.entity.MenuItem;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryMenuItemRepository implements MenuItemRepository {

    private final Map<String, MenuItem> menuItems = new HashMap<>();

    @Override
    public MenuItem save(MenuItem menuItem) {

        if (menuItem == null) {
            throw new IllegalArgumentException("Menu item cannot be null");
        }

        menuItems.put(menuItem.getItemId(), menuItem);

        return menuItem;
    }

    @Override
    public List<MenuItem> findAll() {

        return new ArrayList<>(menuItems.values());
    }

    @Override
    public Optional<MenuItem> findById(String itemId) {

        return Optional.ofNullable(menuItems.get(itemId));
    }

    @Override
    public boolean existsById(String itemId) {

        return menuItems.containsKey(itemId);
    }

    @Override
    public boolean deleteById(String itemId) {

        return menuItems.remove(itemId) != null;
    }
}
