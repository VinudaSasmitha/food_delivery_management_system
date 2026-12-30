package com.fooddelivery.repository;

import com.fooddelivery.entity.Delivery;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class InMemoryDeliveryRepository implements DeliveryRepository {

    private final Map<Long, Delivery> deliveries = new HashMap<>();

    @Override
    public Delivery save(Delivery delivery) {
        if (delivery == null) {
            throw new IllegalArgumentException("Delivery cannot be null");
        }

        deliveries.put(delivery.getDeliveryId(), delivery);

        return delivery;
    }

    @Override
    public List<Delivery> findAll() {
        return new ArrayList<>(deliveries.values());
    }

    @Override
    public Optional<Delivery> findById(Long deliveryId) {
        return Optional.ofNullable(deliveries.get(deliveryId));
    }

    @Override
    public boolean existsById(Long deliveryId) {
        return deliveries.containsKey(deliveryId);
    }

    @Override
    public boolean deleteById(Long deliveryId) {
        return deliveries.remove(deliveryId) != null;
    }
}