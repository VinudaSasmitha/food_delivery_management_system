package com.fooddelivery.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record RestaurantRequest(
        @NotNull @Positive Long restaurantId,
        @NotBlank @Size(max = 120) String restaurantName,
        @NotBlank @Size(max = 300) String address,
        @NotBlank @Pattern(regexp = "\\+?[0-9]{10,15}", message = "must be a valid phone number") String phoneNumber,
        @NotBlank @Email @Size(max = 150) String email,
        boolean available) {
}
