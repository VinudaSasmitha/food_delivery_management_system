package com.fooddelivery.dto;

import com.fooddelivery.enums.PaymentMethod;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record PaymentRequest(
        @NotNull @Positive Long paymentId,
        @NotNull @Positive Long orderId,
        @NotNull @Positive BigDecimal amount,
        @NotNull PaymentMethod paymentMethod) {
}
