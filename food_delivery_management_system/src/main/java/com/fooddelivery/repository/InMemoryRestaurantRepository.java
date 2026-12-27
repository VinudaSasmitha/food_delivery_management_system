
package com.fooddelivery.repository;

import com.fooddelivery.entity.Restaurant;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class InMemoryRestaurantRepository implements RestaurantRepository {

    private final Map<Long, Restaurant> restaurants = new HashMap<>();

    @Override
    public Restaurant save(Restaurant restaurant) {
        if (restaurant == null) {
            throw new IllegalArgumentException("Restaurant cannot be null");
        }

        restaurants.put(restaurant.getRestaurantId(), restaurant);
        return restaurant;
    }

    @Override
    public List<Restaurant> findAll() {
        return new ArrayList<>(restaurants.values());
    }

    @Override
    public Optional<Restaurant> findById(Long restaurantId) {
        return Optional.ofNullable(restaurants.get(restaurantId));
    }

    @Override
    public boolean existsById(Long restaurantId) {
        return restaurants.containsKey(restaurantId);
    }

    @Override
    public boolean deleteById(Long restaurantId) {
        return restaurants.remove(restaurantId) != null;
    }
}
