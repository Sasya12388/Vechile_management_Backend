package com.snist.vehiclerentalsystem.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "reviews")
public class Review {

    // ================= PRIMARY KEY =================
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    // ================= RELATIONSHIPS =================
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "vehicle_id")
    private Vehicle vehicle;

    @ManyToOne
    @JoinColumn(name = "driver_id")
    private Driver driver;

    // ================= DETAILS =================
    private int rating;

    private String comment;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    // ================= CONSTRUCTORS =================
    public Review() {}

    public Review(long id, User user, Vehicle vehicle, Driver driver,
                  int rating, String comment, LocalDateTime createdAt) {
        this.id = id;
        this.user = user;
        this.vehicle = vehicle;
        this.driver = driver;
        this.rating = rating;
        this.comment = comment;
        this.createdAt = createdAt;
    }

    // ================= GETTERS =================

    public long getId() { return id; }

    public User getUser() { return user; }

    public Vehicle getVehicle() { return vehicle; }

    public Driver getDriver() { return driver; }

    public int getRating() { return rating; }

    public String getComment() { return comment; }

    public LocalDateTime getCreatedAt() { return createdAt; }

    // ================= SETTERS =================

    public void setId(long id) { this.id = id; }

    public void setUser(User user) { this.user = user; }

    public void setVehicle(Vehicle vehicle) { this.vehicle = vehicle; }

    public void setDriver(Driver driver) { this.driver = driver; }

    public void setRating(int rating) { this.rating = rating; }

    public void setComment(String comment) { this.comment = comment; }

    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    // ================= toString =================

    @Override
    public String toString() {
        return "Review{" +
                "id=" + id +
                ", rating=" + rating +
                ", comment='" + comment + '\'' +
                '}';
    }
}