package com.fooddelivery.service;

import com.fooddelivery.dto.OrderSummary;
import com.fooddelivery.enums.OrderStatus;
import com.fooddelivery.enums.PaymentMethod;
import com.fooddelivery.enums.PaymentStatus;
import com.fooddelivery.model.*;
import com.fooddelivery.repository.*;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class OrderSummaryTest {

    @Test
    void countsOnlyPaidPaymentsAsRevenue() {
        OrderRepository orders = mock(OrderRepository.class);
        PaymentRepository payments = mock(PaymentRepository.class);
        OrderService service = new OrderService(orders, mock(CustomerRepository.class),
                mock(RestaurantRepository.class), payments, mock(DeliveryRepository.class));

        Restaurant restaurant = new Restaurant(
                1L, "Demo", "Colombo", "0712345678", "demo@example.com", true);
        Order order = new Order(1L, new Customer(1L, "Test", "User",
                "test@example.com", "0771234567", "Colombo"), restaurant, OrderStatus.PLACED);
        order.addOrderItem(new OrderItem(1L,
                new FoodItem("F1", "Rice", BigDecimal.TEN, true, restaurant), 1));

        when(orders.findAll()).thenReturn(List.of(order));
        when(payments.findAll()).thenReturn(List.of(
                new Payment(1L, order, BigDecimal.TEN, PaymentMethod.CASH, PaymentStatus.PAID),
                new Payment(2L, order, BigDecimal.TEN, PaymentMethod.CARD, PaymentStatus.FAILED)));

        OrderSummary summary = service.getSummary();

        assertEquals(1, summary.totalOrders());
        assertEquals(BigDecimal.TEN, summary.totalRevenue());
        assertEquals(1L, summary.ordersByStatus().get(OrderStatus.PLACED));
    }
}
