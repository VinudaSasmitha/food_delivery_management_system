package com.fooddelivery.entity;

import com.fooddelivery.enums.DeliveryStatus;

import java.math.BigDecimal;

public class ExpressDelivery extends Delivery {

    private static final String DELIVERY_TYPE = "EXPRESS";

    private BigDecimal expressSurcharge;

    public ExpressDelivery(Long deliveryId, Order order,
                           Courier courier, String deliveryAddress,
                           BigDecimal deliveryFee,
                           BigDecimal expressSurcharge,
                           DeliveryStatus deliveryStatus) {

        super(deliveryId, order, courier, deliveryAddress,
                deliveryFee, deliveryStatus);

        setExpressSurcharge(expressSurcharge);
    }

    public BigDecimal getExpressSurcharge() {
        return expressSurcharge;
    }

    public void setExpressSurcharge(BigDecimal expressSurcharge) {
        if (expressSurcharge == null ||
                expressSurcharge.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Invalid express surcharge");
        }
        this.expressSurcharge = expressSurcharge;
    }

    public String getDeliveryType() {
        return DELIVERY_TYPE;
    }

    public BigDecimal calculateTotalDeliveryFee() {
        return getDeliveryFee().add(expressSurcharge);
    }
}