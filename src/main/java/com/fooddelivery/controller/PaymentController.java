package com.fooddelivery.controller;

import io.swagger.v3.oas.annotations.Operation;
import com.fooddelivery.dto.PaymentRequest;
import com.fooddelivery.model.Payment;
import com.fooddelivery.enums.PaymentMethod;
import com.fooddelivery.enums.PaymentStatus;
import com.fooddelivery.service.OrderService;
import com.fooddelivery.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;
    private final OrderService orderService;

    public PaymentController(PaymentService paymentService,
                             OrderService orderService) {
        this.paymentService = paymentService;
        this.orderService = orderService;
    }

    @PostMapping
    @Operation(summary = "Create a payment")
    @ResponseStatus(HttpStatus.CREATED)
    public Payment create(@Valid @RequestBody PaymentRequest request) {
        Payment payment = new Payment(
                request.paymentId(),
                orderService.getOrderById(request.orderId()),
                request.amount(),
                request.paymentMethod(),
                PaymentStatus.PENDING);

        return paymentService.createPayment(payment);
    }

    @GetMapping
    @Operation(summary = "List all payments")
    public List<Payment> getAll() {
        return paymentService.getAllPayments();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get one payment by ID")
    public Payment getById(@PathVariable Long id) {
        return paymentService.getPaymentById(id);
    }

    @PatchMapping("/{id}/status")
    @Operation(summary = "Change the status of a payment")
    public Payment updateStatus(@PathVariable Long id,
                                @RequestParam PaymentStatus status) {
        return paymentService.updatePaymentStatus(id, status);
    }

    @PatchMapping("/{id}/method")
    @Operation(summary = "Change the payment method")
    public Payment updateMethod(@PathVariable Long id,
                                @RequestParam PaymentMethod method) {
        return paymentService.updatePaymentMethod(id, method);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a payment")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        paymentService.deletePayment(id);
    }
}