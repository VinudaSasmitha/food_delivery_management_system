
package com.fooddelivery.repository;

import com.fooddelivery.entity.Courier;
import java.util.List;
import java.util.Optional;

public interface CourierRepository {

    Courier save(Courier courier);

    List<Courier> findAll();

    Optional<Courier> findById(String courierId);

    boolean existsById(String courierId);

    boolean deleteById(String courierId);
}
