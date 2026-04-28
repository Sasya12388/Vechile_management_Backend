package com.snist.vehiclerentalsystem.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.snist.vehiclerentalsystem.model.Driver;

@Repository
public interface DriverRepository extends JpaRepository<Driver, Long> {

    // ================= DRIVER AVAILABILITY =================

    // Get all drivers by status (AVAILABLE / BUSY / BLOCKED)
    List<Driver> findByStatus(String status);

    // Get first available driver (used in booking assignment)
    Optional<Driver> findFirstByStatus(String status);

    // ================= AUTHENTICATION =================

    // Find driver by email (for login)
    Optional<Driver> findByEmail(String email);

    // ================= VALIDATION =================

    // Check duplicate license number (registration validation)
    boolean existsByLicenseNumber(String licenseNumber);

    // ================= OPTIONAL EXTRA =================

    // Find drivers by location (for future feature)
    List<Driver> findByLocation(String location);
}