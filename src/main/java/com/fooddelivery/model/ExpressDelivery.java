
package com.fooddelivery.model;

import com.fooddelivery.enums.DeliveryStatus;

import java.math.BigDecimal;

public class ExpressDelivery extends Delivery {

    private BigDecimal expressSurcharge;

    public ExpressDelivery(
            Long deliveryId,
            Order order,
            Courier courier,
            String deliveryAddress,
            BigDecimal distanceKm,
            BigDecimal expressSurcharge,
            DeliveryStatus deliveryStatus) {

        super(deliveryId, order, courier, deliveryAddress,
                distanceKm, deliveryStatus);

        setExpressSurcharge(expressSurcharge);
    }

    public BigDecimal getExpressSurcharge() {
        return expressSurcharge;
    }

    public void setExpressSurcharge(BigDecimal surcharge) {

        if (surcharge == null ||
                surcharge.compareTo(BigDecimal.ZERO) < 0)
            throw new IllegalArgumentException("Invalid express surcharge");

        this.expressSurcharge = surcharge;
    }

    @Override
    public BigDecimal calculateTotalDeliveryFee(BigDecimal ratePerKm) {

        return calculateDistanceFee(ratePerKm)
                .add(expressSurcharge);
    }

    @Override
    public String getDeliveryType() {
        return "EXPRESS";
    }
}
