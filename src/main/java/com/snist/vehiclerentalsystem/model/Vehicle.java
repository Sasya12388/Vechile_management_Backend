package com.snist.vehiclerentalsystem.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "vehicles")
public class Vehicle {

    // ================= PRIMARY KEY =================
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private long id;

    // ================= BASIC DETAILS =================
    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String type; // CAR / BIKE / EV

    @Column(name = "price_per_day", nullable = false)
    private double pricePerDay;

    private double mileage;

    @Column(nullable = false)
    private String location;

    @Column(nullable = false)
    private String status; // AVAILABLE / BOOKED / MAINTENANCE

    // ================= TRACKING =================
    @Column(name = "total_trips")
    private int totalTrips;

    @Column(name = "image_url")
    private String imageUrl;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    // ================= DEFAULT CONSTRUCTOR =================
    public Vehicle() {}

    // ================= PARAMETERIZED CONSTRUCTOR =================
    public Vehicle(long id, String name, String type, double pricePerDay, double mileage,
                   String location, String status, int totalTrips, String imageUrl, LocalDateTime createdAt) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.pricePerDay = pricePerDay;
        this.mileage = mileage;
        this.location = location;
        this.status = status;
        this.totalTrips = totalTrips;
        this.imageUrl = imageUrl;
        this.createdAt = createdAt;
    }

    // ================= GETTERS =================

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public double getPricePerDay() {
        return pricePerDay;
    }

    public double getMileage() {
        return mileage;
    }

    public String getLocation() {
        return location;
    }

    public String getStatus() {
        return status;
    }

    public int getTotalTrips() {
        return totalTrips;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    // ================= SETTERS =================

    public void setId(long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setPricePerDay(double pricePerDay) {
        this.pricePerDay = pricePerDay;
    }

    public void setMileage(double mileage) {
        this.mileage = mileage;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setTotalTrips(int totalTrips) {
        this.totalTrips = totalTrips;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    // ================= toString =================

    @Override
    public String toString() {
        return "Vehicle{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", pricePerDay=" + pricePerDay +
                ", mileage=" + mileage +
                ", location='" + location + '\'' +
                ", status='" + status + '\'' +
                ", totalTrips=" + totalTrips +
                ", imageUrl='" + imageUrl + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}