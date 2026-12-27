
package com.fooddelivery.repository;

import com.fooddelivery.entity.Courier;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class InMemoryCourierRepository implements CourierRepository {

    private final Map<String, Courier> couriers = new HashMap<>();

    @Override
    public Courier save(Courier courier) {
        if (courier == null) {
            throw new IllegalArgumentException("Courier cannot be null");
        }

        couriers.put(courier.getCourierId(), courier);
        return courier;
    }

    @Override
    public List<Courier> findAll() {
        return new ArrayList<>(couriers.values());
    }

    @Override
    public Optional<Courier> findById(String courierId) {
        return Optional.ofNullable(couriers.get(courierId));
    }

    @Override
    public boolean existsById(String courierId) {
        return couriers.containsKey(courierId);
    }

    @Override
    public boolean deleteById(String courierId) {
        return couriers.remove(courierId) != null;
    }
}
