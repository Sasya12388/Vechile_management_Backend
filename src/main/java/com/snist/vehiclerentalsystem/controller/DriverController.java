package com.snist.vehiclerentalsystem.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.snist.vehiclerentalsystem.model.Driver;
import com.snist.vehiclerentalsystem.service.DriverService;

@RestController
@RequestMapping("/drivers")
@CrossOrigin
public class DriverController {

    @Autowired
    private DriverService service;

    // Register Driver
    @PostMapping("/register")
    public ResponseEntity<Driver> register(@RequestBody Driver driver) {
        return ResponseEntity.ok(service.registerDriver(driver));
    }

    // Get All Drivers
    @GetMapping
    public ResponseEntity<List<Driver>> getDrivers() {
        return ResponseEntity.ok(service.getAllDrivers());
    }

    // Block Driver
    @PutMapping("/block/{id}")
    public ResponseEntity<String> blockDriver(@PathVariable long id) {
        service.blockDriver(id);
        return ResponseEntity.ok("Driver blocked");
    }
}