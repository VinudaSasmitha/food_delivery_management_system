
package com.fooddelivery.repository;

import com.fooddelivery.entity.Courier;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryCourierRepository implements CourierRepository {

    private final Map<Long, Courier> couriers = new HashMap<>();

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
    public Optional<Courier> findById(Long courierId) {

        return Optional.ofNullable(couriers.get(courierId));
    }

    @Override
    public boolean existsById(Long courierId) {

        return couriers.containsKey(courierId);
    }

    @Override
    public boolean deleteById(Long courierId) {

        return couriers.remove(courierId) != null;
    }
}
