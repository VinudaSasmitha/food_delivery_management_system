
package com.fooddelivery.repository;

import com.fooddelivery.entity.Payment;

import java.util.List;
import java.util.Optional;

public interface PaymentRepository {

    Payment save(Payment payment);

    List<Payment> findAll();

    Optional<Payment> findById(Long paymentId);

    boolean existsById(Long paymentId);

    boolean deleteById(Long paymentId);
}
