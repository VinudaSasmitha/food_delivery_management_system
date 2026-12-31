package com.fooddelivery.service;

import com.fooddelivery.dto.PopularItem;
import com.fooddelivery.enums.OrderStatus;
import com.fooddelivery.model.*;
import com.fooddelivery.repository.OrderRepository;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class PopularItemServiceTest {

    private final OrderRepository orders = mock(OrderRepository.class);
    private final PopularItemService service = new PopularItemService(orders);

    private final Restaurant restaurant = new Restaurant(
            1L, "Demo", "Colombo", "0712345678", "demo@example.com", true);
    private final Customer customer = new Customer(
            1L, "Test", "User", "test@example.com", "0771234567", "Colombo");

    private Order order(long id, OrderStatus status, String itemId, int quantity) {
        Order order = new Order(id, customer, restaurant, status);
        order.addOrderItem(new OrderItem(id,
                new FoodItem(itemId, itemId, BigDecimal.TEN, true, restaurant), quantity));
        return order;
    }

    @Test
    void ranksItemsByTotalQuantity() {
        when(orders.findAll()).thenReturn(List.of(
                order(1, OrderStatus.PLACED, "A", 1),
                order(2, OrderStatus.PLACED, "B", 3),
                order(3, OrderStatus.DELIVERED, "A", 4)));

        List<PopularItem> result = service.getPopularItems(1);

        assertEquals(List.of(new PopularItem("A", "A", 5)), result);
    }

    @Test
    void ignoresCancelledOrders() {
        when(orders.findAll()).thenReturn(List.of(
                order(1, OrderStatus.CANCELLED, "A", 9)));

        assertEquals(0, service.getPopularItems(3).size());
    }

    @Test
    void rejectsLimitOfZero() {
        assertThrows(IllegalArgumentException.class, () -> service.getPopularItems(0));
    }
}
