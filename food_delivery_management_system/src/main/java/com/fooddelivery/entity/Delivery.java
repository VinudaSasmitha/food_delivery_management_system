package com.fooddelivery.entity;

import com.fooddelivery.enums.DeliveryStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public abstract class Delivery {

    private final Long deliveryId;
    private final Order order;
    private final LocalDateTime createdDate;

    private Courier courier;
    private String deliveryAddress;
    private BigDecimal deliveryFee;
    private DeliveryStatus deliveryStatus;

    public Delivery(Long deliveryId, Order order,
                    Courier courier, String deliveryAddress,
                    BigDecimal deliveryFee,
                    DeliveryStatus deliveryStatus) {

        if (deliveryId == null || deliveryId <= 0) {
            throw new IllegalArgumentException("Invalid delivery ID");
        }

        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null");
        }

        this.deliveryId = deliveryId;
        this.order = order;
        this.createdDate = LocalDateTime.now();

        setCourier(courier);
        setDeliveryAddress(deliveryAddress);
        setDeliveryFee(deliveryFee);
        setDeliveryStatus(deliveryStatus);
    }

    public Long getDeliveryId() {
        return deliveryId;
    }

    public Order getOrder() {
        return order;
    }

    public Courier getCourier() {
        return courier;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public BigDecimal getDeliveryFee() {
        return deliveryFee;
    }

    public DeliveryStatus getDeliveryStatus() {
        return deliveryStatus;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCourier(Courier courier) {
        if (courier == null) {
            throw new IllegalArgumentException("Courier cannot be null");
        }
        this.courier = courier;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        if (deliveryAddress == null || deliveryAddress.isBlank()) {
            throw new IllegalArgumentException("Delivery address cannot be empty");
        }
        this.deliveryAddress = deliveryAddress.trim();
    }

    public void setDeliveryFee(BigDecimal deliveryFee) {
        if (deliveryFee == null ||
                deliveryFee.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Invalid delivery fee");
        }
        this.deliveryFee = deliveryFee;
    }

    public void setDeliveryStatus(DeliveryStatus deliveryStatus) {
        if (deliveryStatus == null) {
            throw new IllegalArgumentException("Delivery status cannot be null");
        }
        this.deliveryStatus = deliveryStatus;
    }
}