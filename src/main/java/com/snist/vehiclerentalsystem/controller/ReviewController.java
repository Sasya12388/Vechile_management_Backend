package com.snist.vehiclerentalsystem.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.snist.vehiclerentalsystem.model.Review;
import com.snist.vehiclerentalsystem.service.ReviewService;
@RestController
@RequestMapping("/reviews")
@CrossOrigin
public class ReviewController {

    @Autowired
    private ReviewService service;

    // Add Review
    @PostMapping("/{userId}/{vehicleId}/{driverId}")
    public ResponseEntity<Review> addReview(
            @PathVariable long userId,
            @PathVariable long vehicleId,
            @PathVariable long driverId,
            @RequestBody Review review) {

        return ResponseEntity.ok(
                service.addReview(userId, vehicleId, driverId, review));
    }

    // Get Reviews by Vehicle
    @GetMapping("/vehicle/{vehicleId}")
    public ResponseEntity<List<Review>> getVehicleReviews(@PathVariable long vehicleId) {
        return ResponseEntity.ok(service.getReviewsByVehicle(vehicleId));
    }
}