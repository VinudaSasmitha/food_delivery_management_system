
package com.fooddelivery.model;

import com.fooddelivery.enums.DeliveryStatus;

import java.math.BigDecimal;

public class StandardDelivery extends Delivery {

    public StandardDelivery(
            Long deliveryId,
            Order order,
            Courier courier,
            String deliveryAddress,
            BigDecimal distanceKm,
            DeliveryStatus deliveryStatus) {

        super(deliveryId, order, courier, deliveryAddress,
                distanceKm, deliveryStatus);
    }

    @Override
    public BigDecimal calculateTotalDeliveryFee(BigDecimal ratePerKm) {
        return calculateDistanceFee(ratePerKm);
    }

    @Override
    public String getDeliveryType() {
        return "STANDARD";
    }
}
