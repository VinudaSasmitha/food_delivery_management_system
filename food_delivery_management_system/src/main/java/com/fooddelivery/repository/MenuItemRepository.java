
package com.fooddelivery.repository;

import com.fooddelivery.entity.MenuItem;

import java.util.List;
import java.util.Optional;

public interface MenuItemRepository {

    MenuItem save(MenuItem menuItem);

    List<MenuItem> findAll();

    Optional<MenuItem> findById(String itemId);

    boolean existsById(String itemId);

    boolean deleteById(String itemId);
}
