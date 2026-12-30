package com.fooddelivery.dto;

import com.fooddelivery.enums.PaymentMethod;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record PaymentRequest(
        @NotNull Long paymentId,
        @NotNull Long orderId,
        @NotNull @Positive BigDecimal amount,
        @NotNull PaymentMethod paymentMethod) {
}