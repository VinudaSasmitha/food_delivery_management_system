package com.fooddelivery.entity;

import com.fooddelivery.enums.DeliveryStatus;

import java.math.BigDecimal;

public class StandardDelivery extends Delivery {

    private static final String DELIVERY_TYPE = "STANDARD";

    public StandardDelivery(Long deliveryId, Order order,
                            Courier courier, String deliveryAddress,
                            BigDecimal deliveryFee,
                            DeliveryStatus deliveryStatus) {

        super(deliveryId, order, courier, deliveryAddress,
                deliveryFee, deliveryStatus);
    }

    public String getDeliveryType() {
        return DELIVERY_TYPE;
    }
}