package com.fooddelivery.dto;

import com.fooddelivery.enums.ItemCategory;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record MenuItemRequest(
        @NotBlank String itemId,
        @NotBlank String itemName,
        @NotNull @Positive BigDecimal itemPrice,
        boolean available,
        @NotNull ItemCategory itemCategory,
        @NotNull Long restaurantId) {
}