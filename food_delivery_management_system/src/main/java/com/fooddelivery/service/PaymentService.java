package com.fooddelivery.service;

import com.fooddelivery.entity.Payment;
import com.fooddelivery.repository.PaymentRepository;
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
            throw new IllegalStateException("Payment ID already exists");
        }

        return paymentRepository.save(payment);
    }

    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    public Payment getPaymentById(Long paymentId) {
        return paymentRepository.findById(paymentId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Payment not found"));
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
            throw new IllegalArgumentException("Payment not found");
        }
    }
}