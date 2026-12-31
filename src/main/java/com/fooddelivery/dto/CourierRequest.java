package com.fooddelivery.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record CourierRequest(
        @NotNull @Positive Long courierId,
        @NotBlank @Size(max = 100) String courierName,
        @NotBlank @Pattern(regexp = "\\+?[0-9]{10,15}", message = "must be a valid phone number") String phoneNumber,
        @NotBlank @Email @Size(max = 150) String email,
        @NotBlank @Size(max = 20) String vehicleNumber) {
}
