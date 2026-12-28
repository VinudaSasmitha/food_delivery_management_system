package com.fooddelivery.repository;

import com.fooddelivery.entity.Customer;

import java.util.List;
import java.util.Optional;

public interface CustomerRepository {

    Customer save(Customer customer);

    List<Customer> findAll();

    Optional<Customer> findById(Long customerId);

    boolean existsById(Long customerId);

    boolean deleteById(Long customerId);
}