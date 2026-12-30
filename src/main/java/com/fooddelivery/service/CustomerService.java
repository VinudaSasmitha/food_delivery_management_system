package com.fooddelivery.service;

import com.fooddelivery.exception.*;

import com.fooddelivery.model.Customer;
import com.fooddelivery.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public Customer createCustomer(Customer customer) {
        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null");
        }

        if (customerRepository.existsById(customer.getCustomerId())) {
            throw new DuplicateResourceException("Customer ID already exists");
        }

        return customerRepository.save(customer);
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public Customer getCustomerById(Long customerId) {
        return customerRepository.findById(customerId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Customer not found"));
    }

    public Customer updateCustomer(Long customerId,
                                   Customer updatedCustomer) {

        Customer existing = getCustomerById(customerId);

        if (updatedCustomer == null) {
            throw new IllegalArgumentException("Customer cannot be null");
        }

        existing.setFirstName(updatedCustomer.getFirstName());
        existing.setLastName(updatedCustomer.getLastName());
        existing.setEmail(updatedCustomer.getEmail());
        existing.setPhoneNumber(updatedCustomer.getPhoneNumber());
        existing.setAddress(updatedCustomer.getAddress());

        if (updatedCustomer.isActive()) {
            existing.activateCustomer();
        } else {
            existing.deactivateCustomer();
        }

        return customerRepository.save(existing);
    }

    public void deleteCustomer(Long customerId) {
        if (!customerRepository.deleteById(customerId)) {
            throw new ResourceNotFoundException("Customer not found");
        }
    }

    public List<Customer> getActiveCustomers() {
        return customerRepository.findAll()
                .stream()
                .filter(Customer::isActive)
                .toList();
    }
}