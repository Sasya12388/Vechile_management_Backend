package com.snist.vehiclerentalsystem.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.snist.vehiclerentalsystem.model.Booking;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

    // Get bookings by user
    List<Booking> findByUserId(long userId);

    // Get bookings by vehicle
    List<Booking> findByVehicleId(long vehicleId);

    // Get bookings by status
    List<Booking> findByStatus(String status);

    // 🚨 Check overlapping bookings (important)
    List<Booking> findByVehicleIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            long vehicleId, LocalDate endDate, LocalDate startDate);
}