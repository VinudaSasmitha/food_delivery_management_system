package com.fooddelivery.repository;

import com.fooddelivery.entity.Customer;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class InMemoryCustomerRepository implements CustomerRepository {

    private final Map<Long, Customer> customers = new HashMap<>();

    @Override
    public Customer save(Customer customer) {

        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null");
        }

        customers.put(customer.getCustomerId(), customer);

        return customer;
    }

    @Override
    public List<Customer> findAll() {
        return new ArrayList<>(customers.values());
    }

    @Override
    public Optional<Customer> findById(Long customerId) {
        return Optional.ofNullable(customers.get(customerId));
    }

    @Override
    public boolean existsById(Long customerId) {
        return customers.containsKey(customerId);
    }

    @Override
    public boolean deleteById(Long customerId) {
        return customers.remove(customerId) != null;
    }
}