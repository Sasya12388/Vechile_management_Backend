package com.snist.vehiclerentalsystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.snist.vehiclerentalsystem.model.Vehicle;
import com.snist.vehiclerentalsystem.repository.VehicleRepository;

@Service
public class VehicleServiceImpl implements VehicleService {

    @Autowired
    private VehicleRepository repo;

    @Override
    public Vehicle addVehicle(Vehicle vehicle) {
        vehicle.setStatus("AVAILABLE");
        return repo.save(vehicle);
    }

    @Override
    public List<Vehicle> getAllVehicles() {
        return repo.findAll();
    }

    @Override
    public Vehicle getVehicleById(long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehicle not found"));
    }

    @Override
    public void deleteVehicle(long id) {
        repo.deleteById(id);
    }
}