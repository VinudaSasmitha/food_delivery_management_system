package com.fooddelivery.entity;

import java.math.BigDecimal;

public class ScheduledDelivery extends Delivery {

    @Override
    public BigDecimal calculateDeliveryFee() {
        // TODO: Implement the coursework's Scheduled delivery distance-based fee rule.
        throw new UnsupportedOperationException("Scheduled delivery fee is not implemented yet");
    }
}
