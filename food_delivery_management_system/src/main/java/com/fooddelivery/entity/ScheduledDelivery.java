package com.fooddelivery.entity;

import com.fooddelivery.enums.DeliveryStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ScheduledDelivery extends Delivery {

    private static final String DELIVERY_TYPE = "SCHEDULED";

    private LocalDateTime scheduledDeliveryTime;

    public ScheduledDelivery(Long deliveryId, Order order,
                             Courier courier, String deliveryAddress,
                             BigDecimal deliveryFee,
                             DeliveryStatus deliveryStatus,
                             LocalDateTime scheduledDeliveryTime) {

        super(deliveryId, order, courier, deliveryAddress,
                deliveryFee, deliveryStatus);

        setScheduledDeliveryTime(scheduledDeliveryTime);
    }

    public LocalDateTime getScheduledDeliveryTime() {
        return scheduledDeliveryTime;
    }

    public void setScheduledDeliveryTime(LocalDateTime scheduledDeliveryTime) {

        if (scheduledDeliveryTime == null ||
                !scheduledDeliveryTime.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException(
                    "Scheduled delivery time must be in the future"
            );
        }

        this.scheduledDeliveryTime = scheduledDeliveryTime;
    }

    public String getDeliveryType() {
        return DELIVERY_TYPE;
    }
}