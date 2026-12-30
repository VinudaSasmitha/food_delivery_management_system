package com.fooddelivery.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RestaurantRequest(
        @NotNull Long restaurantId,
        @NotBlank String restaurantName,
        @NotBlank String address,
        @NotBlank String phoneNumber,
        @NotBlank String email,
        boolean available) {
}