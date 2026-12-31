package com.fooddelivery.strategy;

import com.fooddelivery.model.Delivery;

import java.math.BigDecimal;

public interface DeliveryFeeStrategy {

    BigDecimal calculate(Delivery delivery);
}
