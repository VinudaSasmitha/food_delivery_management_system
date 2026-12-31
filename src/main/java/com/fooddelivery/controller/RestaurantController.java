package com.fooddelivery.controller;

import io.swagger.v3.oas.annotations.Operation;
import com.fooddelivery.dto.RestaurantRequest;
import com.fooddelivery.model.Restaurant;
import com.fooddelivery.service.RestaurantService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/restaurants")
public class RestaurantController {

    private final RestaurantService restaurantService;

    public RestaurantController(RestaurantService restaurantService) {
        this.restaurantService = restaurantService;
    }

    @PostMapping
    @Operation(summary = "Create a restaurant")
    @ResponseStatus(HttpStatus.CREATED)
    public Restaurant create(@Valid @RequestBody RestaurantRequest request) {
        return restaurantService.createRestaurant(toEntity(request));
    }

    @GetMapping
    @Operation(summary = "List all restaurants")
    public List<Restaurant> getAll() {
        return restaurantService.getAllRestaurants();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get one restaurant by ID")
    public Restaurant getById(@PathVariable Long id) {
        return restaurantService.getRestaurantById(id);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a restaurant")
    public Restaurant update(@PathVariable Long id,
                             @Valid @RequestBody RestaurantRequest request) {
        return restaurantService.updateRestaurant(id, toEntity(request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a restaurant")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        restaurantService.deleteRestaurant(id);
    }

    private Restaurant toEntity(RestaurantRequest r) {
        return new Restaurant(r.restaurantId(), r.restaurantName(), r.address(),
                r.phoneNumber(), r.email(), r.available());
    }
}