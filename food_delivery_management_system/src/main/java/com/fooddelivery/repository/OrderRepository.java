
package com.fooddelivery.repository;

import com.fooddelivery.entity.Order;
import java.util.List;
import java.util.Optional;

public interface OrderRepository {

    Order save(Order order);

    List<Order> findAll();

    Optional<Order> findById(String orderId);

    boolean existsById(String orderId);

    boolean deleteById(String orderId);
}
