package com.fooddelivery.entity;

import java.math.BigDecimal;

public class StandardDelivery extends Delivery {

    @Override
    public BigDecimal calculateDeliveryFee() {
        // TODO: Implement the coursework's Standard delivery distance-based fee rule.
        throw new UnsupportedOperationException("Standard delivery fee is not implemented yet");
    }
}
