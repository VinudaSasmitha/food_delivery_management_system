package com.fooddelivery.entity;

import java.math.BigDecimal;

public class ExpressDelivery extends Delivery {

    @Override
    public BigDecimal calculateDeliveryFee() {
        // TODO: Implement the coursework's Express delivery distance-based fee rule.
        throw new UnsupportedOperationException("Express delivery fee is not implemented yet");
    }
}
