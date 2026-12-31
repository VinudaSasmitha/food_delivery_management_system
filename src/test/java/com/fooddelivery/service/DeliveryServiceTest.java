package com.fooddelivery.service;

import com.fooddelivery.enums.DeliveryStatus;
import com.fooddelivery.enums.OrderStatus;
import com.fooddelivery.exception.DuplicateResourceException;
import com.fooddelivery.exception.ResourceNotFoundException;
import com.fooddelivery.model.*;
import com.fooddelivery.repository.CourierRepository;
import com.fooddelivery.repository.DeliveryRepository;
import com.fooddelivery.repository.OrderRepository;
import com.fooddelivery.strategy.DeliveryFeeStrategy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class DeliveryServiceTest {

    private DeliveryRepository deliveries;
    private OrderRepository orders;
    private CourierRepository couriers;
    private DeliveryFeeStrategy feeStrategy;
    private DeliveryService service;

    private Order order;
    private Courier courier;
    private Delivery delivery;

    @BeforeEach
    void setUp() {
        deliveries = mock(DeliveryRepository.class);
        orders = mock(OrderRepository.class);
        couriers = mock(CourierRepository.class);
        feeStrategy = mock(DeliveryFeeStrategy.class);
        service = new DeliveryService(deliveries, orders, couriers, feeStrategy);

        Restaurant restaurant = new Restaurant(
                1L, "Demo", "Colombo", "0712345678", "demo@example.com", true);
        Customer customer = new Customer(
                1L, "Test", "User", "test@example.com", "0771234567", "Colombo");
        order = new Order(1L, customer, restaurant, OrderStatus.PLACED);
        order.addOrderItem(new OrderItem(1L,
                new FoodItem("F1", "Rice", BigDecimal.TEN, true, restaurant), 1));
        courier = new Courier(1L, "Courier", "0761234567", "courier@example.com", "WP 1");
        delivery = new StandardDelivery(1L, order, courier, "Colombo",
                new BigDecimal("5"), DeliveryStatus.ASSIGNED);

        when(orders.findById(1L)).thenReturn(Optional.of(order));
        when(couriers.findById(1L)).thenReturn(Optional.of(courier));
        when(feeStrategy.calculate(delivery)).thenReturn(new BigDecimal("250"));
    }

    @Test
    void createsDeliveryAssignsCourierAndSavesFee() {
        when(deliveries.save(delivery)).thenReturn(delivery);

        Delivery saved = service.createDelivery(delivery);

        assertEquals(new BigDecimal("250"), saved.getDeliveryFee());
        assertFalse(courier.isAvailable());
        verify(deliveries).save(delivery);
    }

    @Test
    void rejectsBusyCourier() {
        courier.assignDelivery();

        assertThrows(IllegalStateException.class, () -> service.createDelivery(delivery));
        verify(deliveries, never()).save(any());
    }

    @Test
    void rejectsSecondDeliveryForSameOrder() {
        when(deliveries.findAll()).thenReturn(List.of(delivery));

        assertThrows(DuplicateResourceException.class,
                () -> service.createDelivery(delivery));
        assertTrue(courier.isAvailable());
    }

    @Test
    void rejectsCancelledOrder() {
        order.setOrderStatus(OrderStatus.CANCELLED);

        assertThrows(IllegalStateException.class, () -> service.createDelivery(delivery));
        assertTrue(courier.isAvailable());
    }

    @Test
    void rejectsUnknownOrder() {
        when(orders.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> service.createDelivery(delivery));
        verify(deliveries, never()).save(any());
    }

    @Test
    void finishingDeliveryFreesCourier() {
        courier.assignDelivery();
        when(deliveries.findById(1L)).thenReturn(Optional.of(delivery));

        service.updateDeliveryStatus(1L, DeliveryStatus.DELIVERED);

        assertTrue(courier.isAvailable());
    }
}
