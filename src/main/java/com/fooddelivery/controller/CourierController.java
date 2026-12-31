package com.fooddelivery.controller;

import io.swagger.v3.oas.annotations.Operation;
import com.fooddelivery.dto.CourierRequest;
import com.fooddelivery.model.Courier;
import com.fooddelivery.service.CourierService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/couriers")
public class CourierController {

    private final CourierService courierService;

    public CourierController(CourierService courierService) {
        this.courierService = courierService;
    }

    @PostMapping
    @Operation(summary = "Create a courier")
    @ResponseStatus(HttpStatus.CREATED)
    public Courier create(@Valid @RequestBody CourierRequest request) {
        return courierService.createCourier(toEntity(request));
    }

    @GetMapping
    @Operation(summary = "List all couriers")
    public List<Courier> getAll() {
        return courierService.getAllCouriers();
    }

    @GetMapping("/available")
    @Operation(summary = "List available couriers")
    public List<Courier> getAvailable() {
        return courierService.getAvailableCouriers();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get one courier by ID")
    public Courier getById(@PathVariable Long id) {
        return courierService.getCourierById(id);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a courier")
    public Courier update(@PathVariable Long id,
                          @Valid @RequestBody CourierRequest request) {
        return courierService.updateCourier(id, toEntity(request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a courier")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        courierService.deleteCourier(id);
    }

    private Courier toEntity(CourierRequest r) {
        return new Courier(r.courierId(), r.courierName(), r.phoneNumber(),
                r.email(), r.vehicleNumber());
    }
}