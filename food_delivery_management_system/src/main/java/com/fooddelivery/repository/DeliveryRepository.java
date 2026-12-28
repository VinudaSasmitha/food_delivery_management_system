package com.fooddelivery.repository;

import com.fooddelivery.entity.Delivery;

import java.util.List;
import java.util.Optional;

public interface DeliveryRepository {

    Delivery save(Delivery delivery);

    List<Delivery> findAll();

    Optional<Delivery> findById(Long deliveryId);

    boolean existsById(Long deliveryId);

    boolean deleteById(Long deliveryId);
}