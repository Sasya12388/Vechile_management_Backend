package com.snist.vehiclerentalsystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.snist.vehiclerentalsystem.model.Review;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {

    // Get reviews of vehicle
    List<Review> findByVehicleId(long vehicleId);

    // Get reviews of driver
    List<Review> findByDriverId(long driverId);
}