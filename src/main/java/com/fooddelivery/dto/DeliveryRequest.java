package com.fooddelivery.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record DeliveryRequest(
        @NotNull Long deliveryId,
        @NotNull Long orderId,
        @NotNull Long courierId,
        @NotBlank String deliveryAddress,
        @NotNull @Positive BigDecimal distanceKm,
        @NotBlank String type,
        BigDecimal expressSurcharge,
        LocalDateTime scheduledDeliveryTime) {
}