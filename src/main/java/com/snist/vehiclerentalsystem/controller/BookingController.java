package com.snist.vehiclerentalsystem.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.snist.vehiclerentalsystem.model.Booking;
import com.snist.vehiclerentalsystem.service.BookingService;
@RestController
@RequestMapping("/bookings")
@CrossOrigin
public class BookingController {

    @Autowired
    private BookingService service;

    // ✅ Create Booking
    @PostMapping("/{userId}/{vehicleId}") // needed driver id also 
    public ResponseEntity<Booking> createBooking(
            @PathVariable long userId,
            @PathVariable long vehicleId,
            @RequestBody Booking booking) {

        return ResponseEntity.ok(service.createBooking(userId, vehicleId, booking));
    }

    // ✅ Get User Bookings
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Booking>> getUserBookings(@PathVariable long userId) {
        return ResponseEntity.ok(service.getBookingsByUser(userId));
    }

    // ✅ Update Status
    @PutMapping("/{id}/status")
    public ResponseEntity<Booking> updateStatus(
            @PathVariable long id,
            @RequestParam String status) {

        return ResponseEntity.ok(service.updateBookingStatus(id, status));
    }

    // ✅ Delete Booking
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBooking(@PathVariable long id) {
        service.deleteBooking(id);
        return ResponseEntity.ok("Booking deleted");
    }
}