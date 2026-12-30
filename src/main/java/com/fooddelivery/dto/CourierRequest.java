package com.fooddelivery.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CourierRequest(
        @NotNull Long courierId,
        @NotBlank String courierName,
        @NotBlank String phoneNumber,
        @NotBlank String email,
        @NotBlank String vehicleNumber) {
}
