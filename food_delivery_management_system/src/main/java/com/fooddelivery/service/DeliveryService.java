package com.fooddelivery.service;

import com.fooddelivery.entity.Delivery;
import com.fooddelivery.entity.Courier;
import com.fooddelivery.entity.Order;
import com.fooddelivery.enums.DeliveryStatus;
import com.fooddelivery.repository.CourierRepository;
import com.fooddelivery.repository.DeliveryRepository;
import com.fooddelivery.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class DeliveryService {

    private final DeliveryRepository deliveryRepository;
    private final OrderRepository orderRepository;
    private final CourierRepository courierRepository;

    public DeliveryService(
            DeliveryRepository deliveryRepository,
            OrderRepository orderRepository,
            CourierRepository courierRepository) {

        this.deliveryRepository = deliveryRepository;
        this.orderRepository = orderRepository;
        this.courierRepository = courierRepository;
    }

    public Delivery createDelivery(Delivery delivery) {

        if (delivery == null) {
            throw new IllegalArgumentException("Delivery cannot be null");
        }

        if (deliveryRepository.existsById(delivery.getDeliveryId())) {
            throw new IllegalStateException("Delivery ID already exists");
        }

        Order storedOrder = orderRepository.findById(
                delivery.getOrder().getOrderId()
        ).orElseThrow(() ->
                new IllegalArgumentException("Order not found"));

        Courier storedCourier = courierRepository.findById(
                delivery.getCourier().getCourierId()
        ).orElseThrow(() ->
                new IllegalArgumentException("Courier not found"));

        storedOrder.validateOrder();

        /*
         * Delivery constructor calls courier.assignDelivery().
         * Therefore, the Courier object passed to the Delivery
         * constructor should be the actual object from the repository.
         */
        if (storedCourier != delivery.getCourier()) {
            throw new IllegalArgumentException(
                    "Use the Courier object retrieved from CourierRepository");
        }

        return deliveryRepository.save(delivery);
    }

    public List<Delivery> getAllDeliveries() {
        return deliveryRepository.findAll();
    }

    public Delivery getDeliveryById(Long deliveryId) {

        return deliveryRepository.findById(deliveryId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Delivery not found"));
    }

    public Delivery updateDeliveryStatus(
            Long deliveryId,
            DeliveryStatus status) {

        Delivery delivery = getDeliveryById(deliveryId);

        delivery.updateDeliveryStatus(status);

        return deliveryRepository.save(delivery);
    }

    public BigDecimal calculateDeliveryFee(
            Long deliveryId,
            BigDecimal ratePerKm) {

        Delivery delivery = getDeliveryById(deliveryId);

        return delivery.calculateTotalDeliveryFee(ratePerKm);
    }

    public List<Delivery> getDeliveriesByCourier(Long courierId) {

        return deliveryRepository.findAll()
                .stream()
                .filter(delivery ->
                        delivery.getCourier().getCourierId().equals(courierId))
                .toList();
    }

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