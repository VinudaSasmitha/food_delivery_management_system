package com.fooddelivery.repository;

import com.fooddelivery.entity.Order;
import java.util.List;
import java.util.Optional;

public interface OrderRepository {

    Order save(Order order);

    List<Order> findAll();

    Optional<Order> findById(Long orderId);

    boolean existsById(Long orderId);

    boolean deleteById(Long orderId);
}