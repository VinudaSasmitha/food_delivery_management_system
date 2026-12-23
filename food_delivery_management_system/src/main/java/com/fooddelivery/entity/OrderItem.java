package com.fooddelivery.entity;

import java.math.BigDecimal;

public class OrderItem {

    private final Long orderItemId;
    private final MenuItem menuItem;
    private final BigDecimal unitPrice;

    private int quantity;

    public OrderItem(Long orderItemId, MenuItem menuItem, int quantity) {

        if (orderItemId == null || orderItemId <= 0) {
            throw new IllegalArgumentException("Invalid order item ID");
        }

        if (menuItem == null) {
            throw new IllegalArgumentException("Menu item cannot be null");
        }

        if (!menuItem.isAvailable()) {
            throw new IllegalArgumentException("Menu item is unavailable");
        }

        this.orderItemId = orderItemId;
        this.menuItem = menuItem;
        this.unitPrice = menuItem.getItemPrice();

        setQuantity(quantity);
    }

    public Long getOrderItemId() {
        return orderItemId;
    }

    public MenuItem getMenuItem() {
        return menuItem;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }
        this.quantity = quantity;
    }

    public BigDecimal calculateSubtotal() {
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }
}