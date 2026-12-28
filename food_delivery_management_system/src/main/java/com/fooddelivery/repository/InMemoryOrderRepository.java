package com.fooddelivery.repository;

import com.fooddelivery.entity.Order;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class InMemoryOrderRepository implements OrderRepository {

    private final Map<Long, Order> orders = new HashMap<>();

    @Override
    public Order save(Order order) {

        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null");
        }

        orders.put(order.getOrderId(), order);

        return order;
    }

    @Override
    public List<Order> findAll() {
        return new ArrayList<>(orders.values());
    }

    @Override
    public Optional<Order> findById(Long orderId) {
        return Optional.ofNullable(orders.get(orderId));
    }

    @Override
    public boolean existsById(Long orderId) {
        return orders.containsKey(orderId);
    }

    @Override
    public boolean deleteById(Long orderId) {
        return orders.remove(orderId) != null;
    }
}