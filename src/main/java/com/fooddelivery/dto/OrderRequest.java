package com.fooddelivery.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record OrderRequest(
        @NotNull Long orderId,
        @NotNull Long customerId,
        @NotNull Long restaurantId,
        @NotEmpty List<@NotNull @Valid OrderItemRequest> items) {
}