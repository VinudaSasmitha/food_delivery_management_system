
package com.fooddelivery.repository;

import com.fooddelivery.model.Restaurant;
import java.util.List;
import java.util.Optional;

public interface RestaurantRepository {

    Restaurant save(Restaurant restaurant);

    List<Restaurant> findAll();

    Optional<Restaurant> findById(Long restaurantId);

    boolean existsById(Long restaurantId);

    boolean deleteById(Long restaurantId);
}
