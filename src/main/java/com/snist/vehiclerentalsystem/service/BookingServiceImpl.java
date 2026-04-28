package com.snist.vehiclerentalsystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.snist.vehiclerentalsystem.model.*;
import com.snist.vehiclerentalsystem.repository.*;

@Service
public class BookingServiceImpl implements BookingService {

    @Autowired private BookingRepository bookingRepo;
    @Autowired private UserRepository userRepo;
    @Autowired private VehicleRepository vehicleRepo;
    @Autowired private DriverRepository driverRepo;

    @Override
    public Booking createBooking(long userId, long vehicleId, Booking booking) {

        User user = userRepo.findById(userId).orElseThrow();
        Vehicle vehicle = vehicleRepo.findById(vehicleId).orElseThrow();

        if (!vehicle.getStatus().equals("AVAILABLE")) {
            throw new RuntimeException("Vehicle not available");
        }

        // Driver logic
        if (!user.isHasLicense()) {
            booking.setDriverRequired(true);
        }

        if (booking.isDriverRequired()) {
            Driver driver = driverRepo.findFirstByStatus("AVAILABLE")
                    .orElseThrow(() -> new RuntimeException("No driver available"));

            booking.setDriver(driver);
            driver.setStatus("BUSY");
            driverRepo.save(driver);
        }

        if (booking.getStartDate() == null || booking.getEndDate() == null) {
            throw new RuntimeException("Start date and End date are required");
        }

        long days = booking.getEndDate().toEpochDay()
                - booking.getStartDate().toEpochDay();
        double price = days * vehicle.getPricePerDay();

        if (booking.isDriverRequired()) {
            price += 500;
        }

        booking.setTotalPrice(price);
        booking.setUser(user);
        booking.setVehicle(vehicle);
        booking.setStatus("PENDING");
        booking.setPaymentStatus("PENDING");

        vehicle.setStatus("BOOKED");
        vehicleRepo.save(vehicle);

        return bookingRepo.save(booking);
    }

    @Override
    public List<Booking> getBookingsByUser(long userId) {
        return bookingRepo.findByUserId(userId);
    }

    @Override
    public List<Booking> getAllBookings() {
        return bookingRepo.findAll();
    }

    @Override
    public Booking updateBookingStatus(long id, String status) {
        Booking b = bookingRepo.findById(id).orElseThrow();
        b.setStatus(status);
        return bookingRepo.save(b);
    }

    @Override
    public void deleteBooking(long id) {
        bookingRepo.deleteById(id);
    }
}