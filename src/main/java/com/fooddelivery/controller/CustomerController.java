package com.fooddelivery.controller;

import com.fooddelivery.dto.CustomerRequest;
import com.fooddelivery.model.Customer;
import com.fooddelivery.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Customer create(@Valid @RequestBody CustomerRequest request) {
        return customerService.createCustomer(toEntity(request));
    }

    @GetMapping
    public List<Customer> getAll() {
        return customerService.getAllCustomers();
    }

    @GetMapping("/active")
    public List<Customer> getActive() {
        return customerService.getActiveCustomers();
    }

    @GetMapping("/{id}")
    public Customer getById(@PathVariable Long id) {
        return customerService.getCustomerById(id);
    }

    @PutMapping("/{id}")
    public Customer update(@PathVariable Long id,
                           @Valid @RequestBody CustomerRequest request) {
        Customer updated = toEntity(request);

        // Keep an inactive customer inactive
        if (!customerService.getCustomerById(id).isActive()) {
            updated.deactivateCustomer();
        }

        return customerService.updateCustomer(id, updated);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        customerService.deleteCustomer(id);
    }

    private Customer toEntity(CustomerRequest r) {
        return new Customer(r.customerId(), r.firstName(), r.lastName(),
                r.email(), r.phoneNumber(), r.address());
    }
}