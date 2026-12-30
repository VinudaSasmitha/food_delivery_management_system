package com.fooddelivery.controller;

import com.fooddelivery.dto.DeliveryRequest;
import com.fooddelivery.model.*;
import com.fooddelivery.enums.DeliveryStatus;
import com.fooddelivery.service.CourierService;
import com.fooddelivery.service.DeliveryService;
import com.fooddelivery.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/deliveries")
public class DeliveryController {

    private final DeliveryService deliveryService;
    private final OrderService orderService;
    private final CourierService courierService;

    public DeliveryController(DeliveryService deliveryService,
                              OrderService orderService,
                              CourierService courierService) {
        this.deliveryService = deliveryService;
        this.orderService = orderService;
        this.courierService = courierService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Delivery create(@Valid @RequestBody DeliveryRequest request) {
        return deliveryService.createDelivery(toEntity(request));
    }

    @GetMapping
    public List<Delivery> getAll() {
        return deliveryService.getAllDeliveries();
    }

    @GetMapping("/{id}")
    public Delivery getById(@PathVariable Long id) {
        return deliveryService.getDeliveryById(id);
    }

    @GetMapping("/courier/{courierId}")
    public List<Delivery> getByCourier(@PathVariable Long courierId) {
        return deliveryService.getDeliveriesByCourier(courierId);
    }

    @PatchMapping("/{id}/status")
    public Delivery updateStatus(@PathVariable Long id,
                                 @RequestParam DeliveryStatus status) {
        return deliveryService.updateDeliveryStatus(id, status);
    }

    @GetMapping("/{id}/fee")
    public BigDecimal getFee(@PathVariable Long id,
                             @RequestParam BigDecimal ratePerKm) {
        return deliveryService.calculateDeliveryFee(id, ratePerKm);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        deliveryService.deleteDelivery(id);
    }

    // Polymorphism: creates the correct Delivery subclass
    private Delivery toEntity(DeliveryRequest r) {
        Order order = orderService.getOrderById(r.orderId());
        Courier courier = courierService.getCourierById(r.courierId());

        return switch (r.type().toUpperCase()) {
            case "STANDARD" -> new StandardDelivery(r.deliveryId(), order, courier,
                    r.deliveryAddress(), r.distanceKm(), DeliveryStatus.ASSIGNED);
            case "EXPRESS" -> new ExpressDelivery(r.deliveryId(), order, courier,
                    r.deliveryAddress(), r.distanceKm(), r.expressSurcharge(),
                    DeliveryStatus.ASSIGNED);
            case "SCHEDULED" -> new ScheduledDelivery(r.deliveryId(), order, courier,
                    r.deliveryAddress(), r.distanceKm(), DeliveryStatus.ASSIGNED,
                    r.scheduledDeliveryTime());
            default -> throw new IllegalArgumentException("Invalid delivery type");
        };
    }
}