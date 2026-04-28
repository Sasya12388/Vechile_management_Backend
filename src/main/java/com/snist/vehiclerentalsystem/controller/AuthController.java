package com.snist.vehiclerentalsystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.snist.vehiclerentalsystem.model.User;
import com.snist.vehiclerentalsystem.model.Driver;
import com.snist.vehiclerentalsystem.service.AuthService;

@RestController
@RequestMapping("/auth")
@CrossOrigin
public class AuthController {

    @Autowired
    private AuthService service;

    // ================= USER LOGIN =================
    @PostMapping("/user/login")
    public ResponseEntity<?> userLogin(@RequestBody User user) {
        return ResponseEntity.ok(service.loginUser(user.getEmail(), user.getPassword()));
    }

    // ================= DRIVER LOGIN =================
    @PostMapping("/driver/login")
    public ResponseEntity<?> driverLogin(@RequestBody Driver driver) {
        return ResponseEntity.ok(service.loginDriver(driver.getEmail(), driver.getPassword()));
    }
}