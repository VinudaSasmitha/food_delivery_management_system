package com.fooddelivery.service;

import com.fooddelivery.entity.Courier;
import com.fooddelivery.repository.CourierRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourierService {

    private final CourierRepository courierRepository;

    public CourierService(CourierRepository courierRepository) {
        this.courierRepository = courierRepository;
    }

    public Courier createCourier(Courier courier) {

        if (courier == null) {
            throw new IllegalArgumentException("Courier cannot be null");
        }

        if (courierRepository.existsById(courier.getCourierId())) {
            throw new IllegalStateException("Courier ID already exists");
        }

        return courierRepository.save(courier);
    }

    public List<Courier> getAllCouriers() {
        return courierRepository.findAll();
    }

    public Courier getCourierById(Long courierId) {

        return courierRepository.findById(courierId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Courier not found"));
    }

    public Courier updateCourier(
            Long courierId,
            Courier updatedCourier) {

        if (updatedCourier == null) {
            throw new IllegalArgumentException("Courier cannot be null");
        }

        Courier existing = getCourierById(courierId);

        existing.setCourierName(updatedCourier.getCourierName());
        existing.setPhoneNumber(updatedCourier.getPhoneNumber());
        existing.setEmail(updatedCourier.getEmail());
        existing.setVehicleNumber(updatedCourier.getVehicleNumber());

        return courierRepository.save(existing);
    }

    public void makeCourierUnavailable(Long courierId) {

        Courier courier = getCourierById(courierId);

        courier.makeUnavailable();

        courierRepository.save(courier);
    }

    public List<Courier> getAvailableCouriers() {

        return courierRepository.findAll()
                .stream()
                .filter(Courier::isAvailable)
                .toList();
    }

    public void deleteCourier(Long courierId) {

        Courier courier = getCourierById(courierId);

        if (!courier.isAvailable()) {
            throw new IllegalStateException(
                    "Cannot delete courier with an active delivery");
        }

        courierRepository.deleteById(courierId);
    }
}