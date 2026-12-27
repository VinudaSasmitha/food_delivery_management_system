
package com.fooddelivery.entity;

import com.fooddelivery.enums.PaymentMethod;
import com.fooddelivery.enums.PaymentStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Payment {

    // Attributes
    private final Long paymentId;
    private final Order order;
    private final BigDecimal amount;
    private final LocalDateTime paymentDate;

    private PaymentMethod paymentMethod;
    private PaymentStatus paymentStatus;

    // Constructor
    public Payment(
            Long paymentId,
            Order order,
            BigDecimal amount,
            PaymentMethod paymentMethod,
            PaymentStatus paymentStatus) {

        if (paymentId == null || paymentId <= 0) {
            throw new IllegalArgumentException("Invalid payment ID");
        }

        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null");
        }

        if (amount == null ||
                amount.compareTo(BigDecimal.ZERO) <= 0) {

            throw new IllegalArgumentException("Invalid payment amount");
        }

        order.validateOrder();

        if (amount.compareTo(order.calculateTotalAmount()) != 0) {
            throw new IllegalArgumentException(
                    "Payment amount does not match order total");
        }

        this.paymentId = paymentId;
        this.order = order;
        this.amount = amount;
        this.paymentDate = LocalDateTime.now();

        setPaymentMethod(paymentMethod);
        setPaymentStatus(paymentStatus);
    }

    // Getters
    public Long getPaymentId() {
        return paymentId;
    }

    public Order getOrder() {
        return order;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public LocalDateTime getPaymentDate() {
        return paymentDate;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }

    // Setters with validation
    public void setPaymentMethod(PaymentMethod paymentMethod) {

        if (paymentMethod == null) {
            throw new IllegalArgumentException("Invalid payment method");
        }

        this.paymentMethod = paymentMethod;
    }

    public void setPaymentStatus(PaymentStatus paymentStatus) {

        if (paymentStatus == null) {
            throw new IllegalArgumentException("Invalid payment status");
        }

        this.paymentStatus = paymentStatus;
    }
}
