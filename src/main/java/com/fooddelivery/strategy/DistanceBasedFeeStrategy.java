package com.fooddelivery.strategy;

import com.fooddelivery.model.Delivery;

import java.math.BigDecimal;

// Variant A: the fee grows with the distance
public class DistanceBasedFeeStrategy implements DeliveryFeeStrategy {

    private final BigDecimal ratePerKm;

    public DistanceBasedFeeStrategy(BigDecimal ratePerKm) {
        this.ratePerKm = ratePerKm;
    }

    @Override
    public BigDecimal calculate(Delivery delivery) {
        // Polymorphism: each Delivery subclass adds its own extras
        return delivery.calculateTotalDeliveryFee(ratePerKm);
    }
}
