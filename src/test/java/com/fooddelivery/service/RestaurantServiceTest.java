package com.fooddelivery.service;

import com.fooddelivery.exception.DuplicateResourceException;
import com.fooddelivery.exception.ResourceNotFoundException;
import com.fooddelivery.model.Restaurant;
import com.fooddelivery.repository.OrderRepository;
import com.fooddelivery.repository.RestaurantRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class RestaurantServiceTest {
    private RestaurantRepository restaurants;
    private OrderRepository orders;
    private RestaurantService service;
    private Restaurant restaurant;

    @BeforeEach void setUp() {
        restaurants = mock(RestaurantRepository.class);
        orders = mock(OrderRepository.class);
        service = new RestaurantService(restaurants, orders);
        restaurant = new Restaurant(1L, "Demo", "Colombo", "0712345678", "demo@example.com", true);
    }

    @Test void createsRestaurant() {
        when(restaurants.existsById(1L)).thenReturn(false);
        when(restaurants.save(restaurant)).thenReturn(restaurant);
        assertSame(restaurant, service.createRestaurant(restaurant));
    }
    @Test void rejectsDuplicateRestaurant() {
        when(restaurants.existsById(1L)).thenReturn(true);
        assertThrows(DuplicateResourceException.class, () -> service.createRestaurant(restaurant));
    }
    @Test void getsRestaurantById() {
        when(restaurants.findById(1L)).thenReturn(Optional.of(restaurant));
        assertSame(restaurant, service.getRestaurantById(1L));
    }
    @Test void missingRestaurantReturnsNotFound() {
        when(restaurants.findById(8L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> service.getRestaurantById(8L));
    }
    @Test void listsRestaurants() {
        when(restaurants.findAll()).thenReturn(List.of(restaurant));
        assertEquals(1, service.getAllRestaurants().size());
    }
}
