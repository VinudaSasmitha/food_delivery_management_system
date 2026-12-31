package com.fooddelivery.service;

import com.fooddelivery.exception.*;

import com.fooddelivery.model.Customer;
import com.fooddelivery.model.Order;
import com.fooddelivery.model.OrderItem;
import com.fooddelivery.model.Restaurant;
import com.fooddelivery.repository.CustomerRepository;
import com.fooddelivery.repository.OrderRepository;
import com.fooddelivery.repository.RestaurantRepository;
import com.fooddelivery.enums.OrderStatus;
import com.fooddelivery.enums.DeliveryStatus;
import com.fooddelivery.repository.PaymentRepository;
import com.fooddelivery.repository.DeliveryRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import com.fooddelivery.dto.OrderSummary;
import com.fooddelivery.enums.PaymentStatus;
import com.fooddelivery.model.Payment;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final RestaurantRepository restaurantRepository;
    private final PaymentRepository paymentRepository;
    private final DeliveryRepository deliveryRepository;

    public OrderService(OrderRepository orderRepository,
                        CustomerRepository customerRepository,
                        RestaurantRepository restaurantRepository,
                        PaymentRepository paymentRepository,
                        DeliveryRepository deliveryRepository) {

        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
        this.restaurantRepository = restaurantRepository;
        this.paymentRepository = paymentRepository;
        this.deliveryRepository = deliveryRepository;
    }

    public Order createOrder(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null");
        }

        if (orderRepository.existsById(order.getOrderId())) {
            throw new DuplicateResourceException("Order ID already exists");
        }

        customerRepository.findById(order.getCustomer().getCustomerId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Customer not found"));

        restaurantRepository.findById(order.getRestaurant().getRestaurantId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Restaurant not found"));

        order.validateOrder();

        return orderRepository.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderById(Long orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order not found"));
    }

    public Order updateOrderStatus(Long orderId,
                                   OrderStatus status) {

        Order order = getOrderById(orderId);

        if (status == OrderStatus.CANCELLED && hasActiveDelivery(orderId)) {
            throw new IllegalStateException("Cancel the delivery before cancelling the order");
        }

        order.setOrderStatus(status);

        return orderRepository.save(order);
    }

    public Order addOrderItem(Long orderId, OrderItem orderItem) {
        Order order = getOrderById(orderId);

        checkItemsCanChange(order);

        order.addOrderItem(orderItem);

        return orderRepository.save(order);
    }

    public Order removeOrderItem(Long orderId, Long orderItemId) {
        Order order = getOrderById(orderId);

        checkItemsCanChange(order);

        if (order.getOrderItems().size() == 1
                && order.getOrderItems().get(0).getOrderItemId().equals(orderItemId)) {
            throw new IllegalStateException("Cannot remove the last order item");
        }

        order.removeOrderItem(orderItemId);

        return orderRepository.save(order);
    }

    public void deleteOrder(Long orderId) {
        if (hasPayment(orderId) || hasDelivery(orderId)) {
            throw new IllegalStateException(
                    "Cannot delete an order that has a payment or delivery");
        }

        if (!orderRepository.deleteById(orderId)) {
            throw new ResourceNotFoundException("Order not found");
        }
    }

    public List<Order> getOrdersByCustomer(Long customerId) {
        return orderRepository.findAll()
                .stream()
                .filter(order ->
                        order.getCustomer().getCustomerId().equals(customerId))
                .toList();
    }

    // Revenue counts only payments with status PAID
    public OrderSummary getSummary() {
        List<Order> orders = orderRepository.findAll();

        BigDecimal revenue = paymentRepository.findAll().stream()
                .filter(payment -> payment.getPaymentStatus() == PaymentStatus.PAID)
                .map(Payment::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Map<OrderStatus, Long> byStatus = orders.stream()
                .collect(Collectors.groupingBy(Order::getOrderStatus, Collectors.counting()));

        return new OrderSummary(orders.size(), revenue, byStatus);
    }

    // Items can change only before the order is accepted or paid
    private void checkItemsCanChange(Order order) {
        if (order.getOrderStatus() != OrderStatus.PLACED) {
            throw new IllegalStateException("Only a PLACED order can be changed");
        }

        if (hasPayment(order.getOrderId())) {
            throw new IllegalStateException("A paid order cannot be changed");
        }
    }

    private boolean hasPayment(Long orderId) {
        return paymentRepository.findAll().stream()
                .anyMatch(payment -> payment.getOrder().getOrderId().equals(orderId));
    }

    private boolean hasDelivery(Long orderId) {
        return deliveryRepository.findAll().stream()
                .anyMatch(delivery -> delivery.getOrder().getOrderId().equals(orderId));
    }

    private boolean hasActiveDelivery(Long orderId) {
        return deliveryRepository.findAll().stream()
                .anyMatch(delivery -> delivery.getOrder().getOrderId().equals(orderId)
                        && delivery.getDeliveryStatus() != DeliveryStatus.DELIVERED
                        && delivery.getDeliveryStatus() != DeliveryStatus.CANCELLED);
    }
}
