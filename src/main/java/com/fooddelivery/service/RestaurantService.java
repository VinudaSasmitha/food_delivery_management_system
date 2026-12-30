package com.fooddelivery.service;

import com.fooddelivery.exception.*;

import com.fooddelivery.model.Restaurant;
import com.fooddelivery.repository.RestaurantRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RestaurantService {

    private final RestaurantRepository restaurantRepository;

    public RestaurantService(RestaurantRepository restaurantRepository) {
        this.restaurantRepository = restaurantRepository;
    }

    public Restaurant createRestaurant(Restaurant restaurant) {
        if (restaurant == null) {
            throw new IllegalArgumentException("Restaurant cannot be null");
        }

        if (restaurantRepository.existsById(restaurant.getRestaurantId())) {
            throw new DuplicateResourceException("Restaurant ID already exists");
        }

        return restaurantRepository.save(restaurant);
    }

    public List<Restaurant> getAllRestaurants() {
        return restaurantRepository.findAll();
    }

    public Restaurant getRestaurantById(Long restaurantId) {
        return restaurantRepository.findById(restaurantId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Restaurant not found"));
    }

    public Restaurant updateRestaurant(Long restaurantId,
                                       Restaurant updatedRestaurant) {

        Restaurant existing = getRestaurantById(restaurantId);

        if (updatedRestaurant == null) {
            throw new IllegalArgumentException("Restaurant cannot be null");
        }

        existing.setRestaurantName(updatedRestaurant.getRestaurantName());
        existing.setAddress(updatedRestaurant.getAddress());
        existing.setPhoneNumber(updatedRestaurant.getPhoneNumber());
        existing.setEmail(updatedRestaurant.getEmail());

        if (updatedRestaurant.isAvailable()) {
            existing.openRestaurant();
        } else {
            existing.closeRestaurant();
        }

        return restaurantRepository.save(existing);
    }

    public void deleteRestaurant(Long restaurantId) {
        if (!restaurantRepository.deleteById(restaurantId)) {
            throw new ResourceNotFoundException("Restaurant not found");
        }
    }
}