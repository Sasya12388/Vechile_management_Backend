package com.snist.vehiclerentalsystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.snist.vehiclerentalsystem.model.Vehicle;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    // Get vehicles by location
    List<Vehicle> findByLocation(String location);

    // Get available vehicles
    List<Vehicle> findByStatus(String status);

    // Filter by type (car/bike/EV)
    List<Vehicle> findByType(String type);

    // Sort by price (low to high)
    List<Vehicle> findAllByOrderByPricePerDayAsc();
}