package com.snist.vehiclerentalsystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.snist.vehiclerentalsystem.model.*;
import com.snist.vehiclerentalsystem.repository.*;

@Service
public class ReviewServiceImpl implements ReviewService {

    @Autowired private ReviewRepository repo;
    @Autowired private UserRepository userRepo;
    @Autowired private VehicleRepository vehicleRepo;
    @Autowired private DriverRepository driverRepo;

    @Override
    public Review addReview(long userId, long vehicleId, long driverId, Review review) {

        review.setUser(userRepo.findById(userId).orElseThrow());
        review.setVehicle(vehicleRepo.findById(vehicleId).orElseThrow());
        review.setDriver(driverRepo.findById(driverId).orElseThrow());

        return repo.save(review);
    }

    @Override
    public List<Review> getReviewsByVehicle(long vehicleId) {
        return repo.findByVehicleId(vehicleId);
    }
}