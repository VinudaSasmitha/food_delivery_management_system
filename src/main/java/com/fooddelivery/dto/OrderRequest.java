package com.fooddelivery.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.List;

public record OrderRequest(
        @NotNull @Positive Long orderId,
        @NotNull @Positive Long customerId,
        @NotNull @Positive Long restaurantId,
        @NotEmpty List<@NotNull @Valid OrderItemRequest> items) {
}
