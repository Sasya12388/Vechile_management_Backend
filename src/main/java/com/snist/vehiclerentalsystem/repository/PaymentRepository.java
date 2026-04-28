package com.snist.vehiclerentalsystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.snist.vehiclerentalsystem.model.Payment;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {

    // Get payments by booking
    List<Payment> findByBookingId(long bookingId);

    // Get payments by status (PAID / PENDING)
    List<Payment> findByStatus(String status);
}