package com.snist.vehiclerentalsystem.service;

import java.util.List;
import com.snist.vehiclerentalsystem.model.Review;

public interface ReviewService {
    Review addReview(long userId, long vehicleId, long driverId, Review review);
    List<Review> getReviewsByVehicle(long vehicleId);
}