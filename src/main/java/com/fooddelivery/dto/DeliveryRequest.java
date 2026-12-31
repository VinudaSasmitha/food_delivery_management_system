package com.fooddelivery.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record DeliveryRequest(
        @NotNull @Positive Long deliveryId,
        @NotNull @Positive Long orderId,
        @NotNull @Positive Long courierId,
        @NotBlank @Size(max = 300) String deliveryAddress,
        @NotNull @Positive BigDecimal distanceKm,
        @NotBlank @Pattern(regexp = "(?i)STANDARD|EXPRESS|SCHEDULED", message = "must be STANDARD, EXPRESS or SCHEDULED") String type,
        @PositiveOrZero BigDecimal expressSurcharge,
        @Future LocalDateTime scheduledDeliveryTime) {

    @AssertTrue(message = "expressSurcharge is required when type is EXPRESS")
    public boolean isExpressSurchargeValid() {
        return type == null || !type.equalsIgnoreCase("EXPRESS")
                || expressSurcharge != null;
    }

    @AssertTrue(message = "scheduledDeliveryTime is required when type is SCHEDULED")
    public boolean isScheduledTimeValid() {
        return type == null || !type.equalsIgnoreCase("SCHEDULED")
                || scheduledDeliveryTime != null;
    }
}
