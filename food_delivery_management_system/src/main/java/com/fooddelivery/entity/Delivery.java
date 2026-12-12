package com.fooddelivery.entity;

import java.math.BigDecimal;

/**
 * Abstract parent for the three delivery types.
 * Variant A uses distance-based delivery fee calculation.
 * TODO: Confirm the fee rates/rules from your coursework before implementing.
 */
public abstract class Delivery {

    public abstract BigDecimal calculateDeliveryFee();
}
