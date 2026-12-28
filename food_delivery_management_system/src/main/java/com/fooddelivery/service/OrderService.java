package com.fooddelivery.service;

import com.fooddelivery.entity.Customer;
import com.fooddelivery.entity.Order;
import com.fooddelivery.entity.OrderItem;
import com.fooddelivery.entity.Restaurant;
import com.fooddelivery.repository.CustomerRepository;
import com.fooddelivery.repository.OrderRepository;
import com.fooddelivery.repository.RestaurantRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final RestaurantRepository restaurantRepository;

    public OrderService(OrderRepository orderRepository,
                        CustomerRepository customerRepository,
                        RestaurantRepository restaurantRepository) {

        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
        this.restaurantRepository = restaurantRepository;
    }

    public Order createOrder(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null");
        }

        if (orderRepository.existsById(order.getOrderId())) {
            throw new IllegalStateException("Order ID already exists");
        }

        customerRepository.findById(order.getCustomer().getCustomerId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Customer not found"));

        restaurantRepository.findById(order.getRestaurant().getRestaurantId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Restaurant not found"));

        order.validateOrder();

        return orderRepository.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderById(Long orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Order not found"));
    }

    public Order updateOrderStatus(Long orderId,
                                   com.fooddelivery.enums.OrderStatus status) {

        Order order = getOrderById(orderId);

        order.setOrderStatus(status);

        return orderRepository.save(order);
    }

    public Order addOrderItem(Long orderId, OrderItem orderItem) {
        Order order = getOrderById(orderId);

        order.addOrderItem(orderItem);

        return orderRepository.save(order);
    }

    public Order removeOrderItem(Long orderId, Long orderItemId) {
        Order order = getOrderById(orderId);

        order.removeOrderItem(orderItemId);

        return orderRepository.save(order);
    }

    public void deleteOrder(Long orderId) {
        if (!orderRepository.deleteById(orderId)) {
            throw new IllegalArgumentException("Order not found");
        }
    }

    public List<Order> getOrdersByCustomer(Long customerId) {
        return orderRepository.findAll()
                .stream()
                .filter(order ->
                        order.getCustomer().getCustomerId().equals(customerId))
                .toList();
    }
}