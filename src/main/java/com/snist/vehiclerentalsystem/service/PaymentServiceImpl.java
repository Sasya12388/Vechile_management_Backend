package com.snist.vehiclerentalsystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.snist.vehiclerentalsystem.model.*;
import com.snist.vehiclerentalsystem.repository.*;

@Service
public class PaymentServiceImpl implements PaymentService {

    @Autowired private PaymentRepository repo;
    @Autowired private BookingRepository bookingRepo;

    @Override
    public Payment makePayment(long bookingId, Payment payment) {

        Booking booking = bookingRepo.findById(bookingId).orElseThrow();

        payment.setBooking(booking);
        payment.setStatus("PAID");

        booking.setPaymentStatus("PAID");
        bookingRepo.save(booking);

        return repo.save(payment);
    }

    @Override
    public List<Payment> getAllPayments() {
        return repo.findAll();
    }
}