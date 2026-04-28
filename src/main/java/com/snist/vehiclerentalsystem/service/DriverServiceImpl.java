package com.snist.vehiclerentalsystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.snist.vehiclerentalsystem.model.Driver;
import com.snist.vehiclerentalsystem.repository.DriverRepository;

@Service
public class DriverServiceImpl implements DriverService {

    @Autowired
    private DriverRepository repo;

    @Override
    public Driver registerDriver(Driver driver) {
        driver.setStatus("AVAILABLE");
        return repo.save(driver);
    }

    @Override
    public List<Driver> getAllDrivers() {
        return repo.findAll();
    }

    @Override
    public Driver getAvailableDriver() {
        return repo.findFirstByStatus("AVAILABLE")
                .orElseThrow(() -> new RuntimeException("No drivers available"));
    }

    @Override
    public void blockDriver(long id) {
        Driver driver = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Driver not found"));
        driver.setStatus("BLOCKED");
        repo.save(driver);
    }
}