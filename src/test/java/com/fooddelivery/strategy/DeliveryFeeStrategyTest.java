package com.fooddelivery.strategy;

import com.fooddelivery.enums.DeliveryStatus;
import com.fooddelivery.enums.OrderStatus;
import com.fooddelivery.model.*;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.assertEquals;

class DeliveryFeeStrategyTest {
    private Delivery sampleDelivery() {
        Restaurant restaurant = new Restaurant(1L, "Demo", "Colombo", "0712345678", "demo@example.com", true);
        Customer customer = new Customer(1L, "Test", "User", "test@example.com", "0771234567", "Colombo");
        FoodItem item = new FoodItem("F1", "Rice", new BigDecimal("500"), true, restaurant);
        Order order = new Order(1L, customer, restaurant, OrderStatus.PLACED);
        order.addOrderItem(new OrderItem(1L, item, 1));
        Courier courier = new Courier(1L, "Courier", "0761234567", "courier@example.com", "WP ABC 1");
        return new StandardDelivery(1L, order, courier, "Colombo", new BigDecimal("4"), DeliveryStatus.ASSIGNED);
    }
    @Test void flatStrategyReturnsConfiguredFee() {
        FlatFeeStrategy strategy = new FlatFeeStrategy(new BigDecimal("300"));
        assertEquals(new BigDecimal("300"), strategy.calculate(sampleDelivery()));
    }
    @Test void distanceStrategyCalculatesDistanceTimesRate() {
        DistanceBasedFeeStrategy strategy = new DistanceBasedFeeStrategy(new BigDecimal("50"));
        assertEquals(new BigDecimal("200"), strategy.calculate(sampleDelivery()));
    }
}
