package com.fooddelivery.service;

import com.fooddelivery.exception.*;

import com.fooddelivery.model.Payment;
import com.fooddelivery.enums.PaymentStatus;
import com.fooddelivery.repository.PaymentRepository;
import com.fooddelivery.enums.OrderStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    public Payment createPayment(Payment payment) {
        if (payment == null) {
            throw new IllegalArgumentException("Payment cannot be null");
        }

        if (paymentRepository.existsById(payment.getPaymentId())) {
            throw new DuplicateResourceException("Payment ID already exists");
        }

        if (payment.getOrder().getOrderStatus() == OrderStatus.CANCELLED) {
            throw new IllegalStateException("Cannot pay for a cancelled order");
        }

        // An order cannot be paid twice (a failed payment can be retried)
        boolean alreadyPaid = paymentRepository.findAll().stream()
                .anyMatch(existing -> existing.getOrder().getOrderId()
                        .equals(payment.getOrder().getOrderId())
                        && existing.getPaymentStatus() != PaymentStatus.FAILED);

        if (alreadyPaid) {
            throw new DuplicateResourceException("Order already has a payment");
        }

        return paymentRepository.save(payment);
    }

    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    public Payment getPaymentById(Long paymentId) {
        return paymentRepository.findById(paymentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Payment not found"));
    }

    public Payment updatePaymentStatus(
            Long paymentId,
            com.fooddelivery.enums.PaymentStatus status) {

        Payment payment = getPaymentById(paymentId);

        payment.setPaymentStatus(status);

        return paymentRepository.save(payment);
    }

    public Payment updatePaymentMethod(
            Long paymentId,
            com.fooddelivery.enums.PaymentMethod method) {

        Payment payment = getPaymentById(paymentId);

        payment.setPaymentMethod(method);

        return paymentRepository.save(payment);
    }

    public void deletePayment(Long paymentId) {
        if (!paymentRepository.deleteById(paymentId)) {
            throw new ResourceNotFoundException("Payment not found");
        }
    }
}