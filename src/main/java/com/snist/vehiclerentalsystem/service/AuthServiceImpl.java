package com.snist.vehiclerentalsystem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.snist.vehiclerentalsystem.model.User;
import com.snist.vehiclerentalsystem.model.Driver;
import com.snist.vehiclerentalsystem.repository.UserRepository;
import com.snist.vehiclerentalsystem.repository.DriverRepository;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private DriverRepository driverRepo;

    // ================= USER LOGIN =================
    @Override
    public User loginUser(String email, String password) {

        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Password validation
        if (!user.getPassword().equals(password)) {
            throw new RuntimeException("Invalid password");
        }

        // Check user status
        if (!user.getStatus().equalsIgnoreCase("ACTIVE")) {
            throw new RuntimeException("User account is not active");
        }

        return user;
    }

    // ================= DRIVER LOGIN =================
    @Override
    public Driver loginDriver(String email, String password) {

        Driver driver = driverRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Driver not found"));

        // Password validation
        if (!driver.getPassword().equals(password)) {
            throw new RuntimeException("Invalid password");
        }

        // Check driver status
        if (driver.getStatus().equalsIgnoreCase("BLOCKED")) {
            throw new RuntimeException("Driver is blocked by admin");
        }

        return driver;
    }
}