package com.fooddelivery.service;

import com.fooddelivery.exception.*;

import com.fooddelivery.model.Restaurant;
import com.fooddelivery.repository.RestaurantRepository;
import com.fooddelivery.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RestaurantService {

    private final RestaurantRepository restaurantRepository;
    private final OrderRepository orderRepository;

    public RestaurantService(RestaurantRepository restaurantRepository,
            OrderRepository orderRepository) {
        this.restaurantRepository = restaurantRepository;
        this.orderRepository = orderRepository;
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
        boolean hasOrders = orderRepository.findAll().stream()
                .anyMatch(order -> order.getRestaurant().getRestaurantId().equals(restaurantId));

        if (hasOrders) {
            throw new IllegalStateException("Cannot delete a restaurant that has orders");
        }

        if (!restaurantRepository.deleteById(restaurantId)) {
            throw new ResourceNotFoundException("Restaurant not found");
        }
    }
}