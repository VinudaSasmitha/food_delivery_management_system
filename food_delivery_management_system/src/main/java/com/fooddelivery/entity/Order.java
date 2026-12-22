package com.fooddelivery.entity;

import com.fooddelivery.enums.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class Order {

    private final Long orderId;
    private final Customer customer;
    private final Restaurant restaurant;
    private final LocalDateTime orderDate;

    private final List<OrderItem> orderItems;

    private OrderStatus orderStatus;

    public Order(Long orderId, Customer customer,
                 Restaurant restaurant, OrderStatus orderStatus) {

        if (orderId == null || orderId <= 0) {
            throw new IllegalArgumentException("Invalid order ID");
        }

        if (customer == null || restaurant == null || orderStatus == null) {
            throw new IllegalArgumentException("Invalid order information");
        }

        this.orderId = orderId;
        this.customer = customer;
        this.restaurant = restaurant;
        this.orderStatus = orderStatus;
        this.orderDate = LocalDateTime.now();

        this.orderItems = new ArrayList<>();
    }

    public Long getOrderId() {
        return orderId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Restaurant getRestaurant() {
        return restaurant;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public List<OrderItem> getOrderItems() {
        return Collections.unmodifiableList(orderItems);
    }

    public void setOrderStatus(OrderStatus orderStatus) {
        if (orderStatus == null) {
            throw new IllegalArgumentException("Order status cannot be null");
        }
        this.orderStatus = orderStatus;
    }

    public void addOrderItem(OrderItem orderItem) {
        if (orderItem == null) {
            throw new IllegalArgumentException("Order item cannot be null");
        }
        orderItems.add(orderItem);
    }

    public void removeOrderItem(Long orderItemId) {

        if (orderItemId == null) {
            throw new IllegalArgumentException("Order item ID cannot be null");
        }

        Iterator<OrderItem> iterator = orderItems.iterator();

        while (iterator.hasNext()) {
            OrderItem item = iterator.next();

            if (item.getOrderItemId().equals(orderItemId)) {
                iterator.remove();
                return;
            }
        }

        throw new IllegalArgumentException("Order item not found");
    }

    public BigDecimal calculateTotalAmount() {

        BigDecimal total = BigDecimal.ZERO;

        for (OrderItem item : orderItems) {
            total = total.add(item.calculateSubtotal());
        }

        return total;
    }

    public int getTotalQuantity() {

        int totalQuantity = 0;

        for (OrderItem item : orderItems) {
            totalQuantity += item.getQuantity();
        }

        return totalQuantity;
    }
}