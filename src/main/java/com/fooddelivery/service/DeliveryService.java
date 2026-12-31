package com.fooddelivery.service;

import com.fooddelivery.exception.*;

import com.fooddelivery.model.Delivery;
import com.fooddelivery.model.Courier;
import com.fooddelivery.model.Order;
import com.fooddelivery.enums.DeliveryStatus;
import com.fooddelivery.repository.DeliveryRepository;
import com.fooddelivery.repository.OrderRepository;
import com.fooddelivery.repository.CourierRepository;

import com.fooddelivery.enums.OrderStatus;
import com.fooddelivery.strategy.DeliveryFeeStrategy;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class DeliveryService {

    private final DeliveryRepository deliveryRepository;
    private final OrderRepository orderRepository;
    private final CourierRepository courierRepository;
    private final DeliveryFeeStrategy feeStrategy;

    public DeliveryService(
            DeliveryRepository deliveryRepository,
            OrderRepository orderRepository,
            CourierRepository courierRepository,
            DeliveryFeeStrategy feeStrategy) {

        this.deliveryRepository = deliveryRepository;
        this.orderRepository = orderRepository;
        this.courierRepository = courierRepository;
        this.feeStrategy = feeStrategy;
    }

    // Create a new delivery
    public Delivery createDelivery(Delivery delivery) {

        if (delivery == null) {
            throw new IllegalArgumentException(
                    "Delivery cannot be null");
        }

        if (deliveryRepository.existsById(delivery.getDeliveryId())) {
            throw new DuplicateResourceException(
                    "Delivery ID already exists");
        }

        // Check whether order exists
        Order storedOrder = orderRepository.findById(
                delivery.getOrder().getOrderId()
        ).orElseThrow(() ->
                new ResourceNotFoundException("Order not found"));

        // Check whether courier exists
        Courier storedCourier = courierRepository.findById(
                delivery.getCourier().getCourierId()
        ).orElseThrow(() ->
                new ResourceNotFoundException("Courier not found"));

        // Ensure the delivery uses the actual repository courier object
        if (storedCourier != delivery.getCourier()) {
            throw new IllegalArgumentException(
                    "Use the Courier object retrieved from CourierRepository");
        }

        // Validate order
        storedOrder.validateOrder();

        if (storedOrder.getOrderStatus() == OrderStatus.CANCELLED) {
            throw new IllegalStateException("Cannot deliver a cancelled order");
        }

        // New delivery cannot start in a finished state
        if (delivery.getDeliveryStatus() == DeliveryStatus.DELIVERED
                || delivery.getDeliveryStatus() == DeliveryStatus.CANCELLED) {

            throw new IllegalArgumentException(
                    "New delivery cannot have a finished status");
        }

        // An order can have only one delivery
        boolean orderHasDelivery = deliveryRepository.findAll().stream()
                .anyMatch(existing -> existing.getOrder().getOrderId()
                        .equals(storedOrder.getOrderId()));

        if (orderHasDelivery) {
            throw new DuplicateResourceException("Order already has a delivery");
        }

        // Assign courier only after all validations
        delivery.setDeliveryFee(feeStrategy.calculate(delivery));

        storedCourier.assignDelivery();

        return deliveryRepository.save(delivery);
    }

    // Get all deliveries
    public List<Delivery> getAllDeliveries() {
        return deliveryRepository.findAll();
    }

    // Get delivery by ID
    public Delivery getDeliveryById(Long deliveryId) {

        return deliveryRepository.findById(deliveryId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Delivery not found"));
    }

    // Update delivery status
    public Delivery updateDeliveryStatus(
            Long deliveryId,
            DeliveryStatus status) {

        Delivery delivery = getDeliveryById(deliveryId);

        delivery.updateDeliveryStatus(status);

        return deliveryRepository.save(delivery);
    }

    // The fee is calculated when the delivery is created
    public BigDecimal calculateDeliveryFee(Long deliveryId) {
        return getDeliveryById(deliveryId).getDeliveryFee();
    }

    // Get deliveries assigned to a courier
    public List<Delivery> getDeliveriesByCourier(Long courierId) {

        return deliveryRepository.findAll()
                .stream()
                .filter(delivery ->
                        delivery.getCourier().getCourierId().equals(courierId))
                .toList();
    }

    // Delete delivery
    public void deleteDelivery(Long deliveryId) {

        Delivery delivery = getDeliveryById(deliveryId);

        if (delivery.getDeliveryStatus() != DeliveryStatus.DELIVERED
                && delivery.getDeliveryStatus() != DeliveryStatus.CANCELLED) {

            throw new IllegalStateException(
                    "Cannot delete an active delivery");
        }

        deliveryRepository.deleteById(deliveryId);
    }
}