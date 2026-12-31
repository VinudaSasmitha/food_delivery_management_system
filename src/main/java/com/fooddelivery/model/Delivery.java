
package com.fooddelivery.model;

import com.fooddelivery.enums.DeliveryStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public abstract class Delivery {

    private final Long deliveryId;
    private final Order order;
    private final LocalDateTime createdDate;
    private final BigDecimal distanceKm;

    private final Courier courier;

    private String deliveryAddress;
    private DeliveryStatus deliveryStatus;
    private BigDecimal deliveryFee;

    public Delivery(
            Long deliveryId,
            Order order,
            Courier courier,
            String deliveryAddress,
            BigDecimal distanceKm,
            DeliveryStatus deliveryStatus) {

        if (deliveryId == null || deliveryId <= 0)
            throw new IllegalArgumentException("Invalid delivery ID");

        if (order == null)
            throw new IllegalArgumentException("Order cannot be null");

        if (courier == null)
            throw new IllegalArgumentException("Courier cannot be null");

        if (distanceKm == null ||
                distanceKm.compareTo(BigDecimal.ZERO) <= 0)
            throw new IllegalArgumentException("Invalid delivery distance");

        if (deliveryStatus == null)
            throw new IllegalArgumentException("Invalid delivery status");

        order.validateOrder();

        this.deliveryId = deliveryId;
        this.order = order;
        this.courier = courier;
        this.distanceKm = distanceKm;
        this.createdDate = LocalDateTime.now();

        setDeliveryAddress(deliveryAddress);

        this.deliveryStatus = deliveryStatus;
    }

    public Long getDeliveryId() { return deliveryId; }
    public Order getOrder() { return order; }
    public Courier getCourier() { return courier; }
    public String getDeliveryAddress() { return deliveryAddress; }
    public BigDecimal getDistanceKm() { return distanceKm; }
    public DeliveryStatus getDeliveryStatus() { return deliveryStatus; }
    public LocalDateTime getCreatedDate() { return createdDate; }
    public BigDecimal getDeliveryFee() { return deliveryFee; }

    public void setDeliveryFee(BigDecimal fee) {
        if (fee == null || fee.compareTo(BigDecimal.ZERO) < 0)
            throw new IllegalArgumentException("Invalid delivery fee");

        this.deliveryFee = fee;
    }

    public void setDeliveryAddress(String address) {
        if (address == null || address.isBlank())
            throw new IllegalArgumentException("Invalid delivery address");

        this.deliveryAddress = address.trim();
    }

    public abstract String getDeliveryType();

    public abstract BigDecimal calculateTotalDeliveryFee(
            BigDecimal ratePerKm);

    protected BigDecimal calculateDistanceFee(BigDecimal ratePerKm) {

        if (ratePerKm == null ||
                ratePerKm.compareTo(BigDecimal.ZERO) < 0)
            throw new IllegalArgumentException("Invalid distance rate");

        return distanceKm.multiply(ratePerKm);
    }

    public void updateDeliveryStatus(DeliveryStatus status) {

        if (status == null)
            throw new IllegalArgumentException("Invalid delivery status");

        if (deliveryStatus == DeliveryStatus.DELIVERED ||
                deliveryStatus == DeliveryStatus.CANCELLED)
            throw new IllegalStateException("Delivery already finished");

        this.deliveryStatus = status;

        if (status == DeliveryStatus.DELIVERED ||
                status == DeliveryStatus.CANCELLED) {
            courier.completeDelivery();
        }
    }
}
