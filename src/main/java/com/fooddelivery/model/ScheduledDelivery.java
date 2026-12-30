
package com.fooddelivery.model;

import com.fooddelivery.enums.DeliveryStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ScheduledDelivery extends Delivery {

    private LocalDateTime scheduledDeliveryTime;

    public ScheduledDelivery(
            Long deliveryId,
            Order order,
            Courier courier,
            String deliveryAddress,
            BigDecimal distanceKm,
            DeliveryStatus deliveryStatus,
            LocalDateTime scheduledDeliveryTime) {

        super(deliveryId, order, courier, deliveryAddress,
                distanceKm, deliveryStatus);

        setScheduledDeliveryTime(scheduledDeliveryTime);
    }

    public LocalDateTime getScheduledDeliveryTime() {
        return scheduledDeliveryTime;
    }

    public void setScheduledDeliveryTime(LocalDateTime time) {

        if (time == null || !time.isAfter(LocalDateTime.now()))
            throw new IllegalArgumentException(
                    "Scheduled time must be in the future");

        this.scheduledDeliveryTime = time;
    }

    @Override
    public BigDecimal calculateTotalDeliveryFee(BigDecimal ratePerKm) {
        return calculateDistanceFee(ratePerKm);
    }

    @Override
    public String getDeliveryType() {
        return "SCHEDULED";
    }
}
