package com.snist.vehiclerentalsystem.service;

import java.util.List;
import com.snist.vehiclerentalsystem.model.Booking;

public interface BookingService {

    Booking createBooking(long userId, long vehicleId, Booking booking);

    List<Booking> getBookingsByUser(long userId);

    List<Booking> getAllBookings();

    Booking updateBookingStatus(long id, String status);

    void deleteBooking(long id);
}