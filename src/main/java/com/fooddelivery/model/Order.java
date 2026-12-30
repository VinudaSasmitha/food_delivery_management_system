
package com.fooddelivery.model;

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

        if (orderId == null || orderId <= 0)
            throw new IllegalArgumentException("Invalid order ID");

        if (customer == null || restaurant == null || orderStatus == null)
            throw new IllegalArgumentException("Invalid order information");

        if (!customer.isActive())
            throw new IllegalStateException("Customer is inactive");

        if (!restaurant.isAvailable())
            throw new IllegalStateException("Restaurant is unavailable");

        this.orderId = orderId;
        this.customer = customer;
        this.restaurant = restaurant;
        this.orderStatus = orderStatus;
        this.orderDate = LocalDateTime.now();

        this.orderItems = new ArrayList<>();
    }

    public Long getOrderId() { return orderId; }
    public Customer getCustomer() { return customer; }
    public Restaurant getRestaurant() { return restaurant; }
    public LocalDateTime getOrderDate() { return orderDate; }
    public OrderStatus getOrderStatus() { return orderStatus; }

    public List<OrderItem> getOrderItems() {
        return Collections.unmodifiableList(orderItems);
    }

    public void setOrderStatus(OrderStatus status) {
        if (status == null)
            throw new IllegalArgumentException("Invalid order status");

        if (orderStatus == OrderStatus.DELIVERED
                || orderStatus == OrderStatus.CANCELLED)
            throw new IllegalStateException("Order already finished");

        this.orderStatus = status;
    }

    public void addOrderItem(OrderItem orderItem) {

        if (orderItem == null)
            throw new IllegalArgumentException("Order item cannot be null");

        if (orderItem.getMenuItem().getRestaurant().getRestaurantId()
                .equals(restaurant.getRestaurantId()) == false) {

            throw new IllegalArgumentException(
                    "All order items must belong to the same restaurant");
        }

        for (OrderItem item : orderItems) {
            if (item.getOrderItemId().equals(orderItem.getOrderItemId())) {
                throw new IllegalArgumentException("Duplicate order item ID");
            }
        }

        orderItems.add(orderItem);
    }

    public void removeOrderItem(Long orderItemId) {

        if (orderItemId == null)
            throw new IllegalArgumentException("Invalid order item ID");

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

        int total = 0;

        for (OrderItem item : orderItems) {
            total += item.getQuantity();
        }

        return total;
    }

    public void validateOrder() {
        if (orderItems.isEmpty())
            throw new IllegalStateException("Order must contain items");
    }
}
