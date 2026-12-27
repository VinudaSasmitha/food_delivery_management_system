
package com.fooddelivery.repository;

import com.fooddelivery.entity.Customer;
import java.util.List;
import java.util.Optional;

public interface CustomerRepository {

    Customer save(Customer customer);

    List<Customer> findAll();

    Optional<Customer> findById(String customerId);

    boolean existsById(String customerId);

    boolean deleteById(String customerId);
}
