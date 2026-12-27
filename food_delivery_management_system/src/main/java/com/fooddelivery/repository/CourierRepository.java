
package com.fooddelivery.repository;

import com.fooddelivery.entity.Courier;

import java.util.List;
import java.util.Optional;

public interface CourierRepository {

    Courier save(Courier courier);

    List<Courier> findAll();

    Optional<Courier> findById(Long courierId);

    boolean existsById(Long courierId);

    boolean deleteById(Long courierId);
}
