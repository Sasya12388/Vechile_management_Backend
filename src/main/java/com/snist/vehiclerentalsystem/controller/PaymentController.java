package com.snist.vehiclerentalsystem.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.snist.vehiclerentalsystem.model.Payment;
import com.snist.vehiclerentalsystem.service.PaymentService;
@RestController
@RequestMapping("/payments")
@CrossOrigin
public class PaymentController {

    @Autowired
    private PaymentService service;

    // Make Payment
    @PostMapping("/{bookingId}")
    public ResponseEntity<Payment> makePayment(
            @PathVariable long bookingId,
            @RequestBody Payment payment) {

        return ResponseEntity.ok(service.makePayment(bookingId, payment));
    }

    // Get All Payments
    @GetMapping
    public ResponseEntity<List<Payment>> getPayments() {
        return ResponseEntity.ok(service.getAllPayments());
    }
}