package com.snist.vehiclerentalsystem.service;

import java.util.List;
import com.snist.vehiclerentalsystem.model.Payment;

public interface PaymentService {
    Payment makePayment(long bookingId, Payment payment);
    List<Payment> getAllPayments();
}