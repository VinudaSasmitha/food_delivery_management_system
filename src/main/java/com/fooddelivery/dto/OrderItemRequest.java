package com.fooddelivery.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record OrderItemRequest(
        @NotNull @Positive Long orderItemId,
        @NotBlank @Size(max = 30) String menuItemId,
        @Positive int quantity) {
}
