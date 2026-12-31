package com.fooddelivery.strategy;

import com.fooddelivery.model.Delivery;

import java.math.BigDecimal;

// Standard rule: same base fee for every distance
public class FlatFeeStrategy implements DeliveryFeeStrategy {

    private final BigDecimal flatFee;

    public FlatFeeStrategy(BigDecimal flatFee) {
        this.flatFee = flatFee;
    }

    @Override
    public BigDecimal calculate(Delivery delivery) {
        // Rate 0 leaves only the subclass extras, such as the express surcharge
        return delivery.calculateTotalDeliveryFee(BigDecimal.ZERO).add(flatFee);
    }
}
