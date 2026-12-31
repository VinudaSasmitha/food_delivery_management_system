package com.fooddelivery.dto;

import com.fooddelivery.enums.ItemCategory;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record MenuItemRequest(
        @NotBlank @Size(max = 30) String itemId,
        @NotBlank @Size(max = 120) String itemName,
        @NotNull @Positive BigDecimal itemPrice,
        boolean available,
        @NotNull ItemCategory itemCategory,
        @NotNull @Positive Long restaurantId) {
}
