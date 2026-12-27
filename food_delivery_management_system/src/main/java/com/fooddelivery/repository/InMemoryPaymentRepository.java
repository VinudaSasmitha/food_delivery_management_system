
package com.fooddelivery.repository;

import com.fooddelivery.entity.Payment;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryPaymentRepository implements PaymentRepository {

    private final Map<Long, Payment> payments = new HashMap<>();

    @Override
    public Payment save(Payment payment) {

        if (payment == null) {
            throw new IllegalArgumentException("Payment cannot be null");
        }

        payments.put(payment.getPaymentId(), payment);

        return payment;
    }

    @Override
    public List<Payment> findAll() {

        return new ArrayList<>(payments.values());
    }

    @Override
    public Optional<Payment> findById(Long paymentId) {

        return Optional.ofNullable(payments.get(paymentId));
    }

    @Override
    public boolean existsById(Long paymentId) {

        return payments.containsKey(paymentId);
    }

    @Override
    public boolean deleteById(Long paymentId) {

        return payments.remove(paymentId) != null;
    }
}
