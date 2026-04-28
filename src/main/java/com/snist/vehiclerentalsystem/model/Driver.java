package com.snist.vehiclerentalsystem.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "drivers")
public class Driver {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private long id;

    @Column(nullable = false)
    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    private String phone;

    @Column(name = "license_number", nullable = false)
    private String licenseNumber;

    private double rating;

    @Column(name = "total_trips")
    private int totalTrips;

    @Column(nullable = false)
    private String status;

    private String location;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    // DEFAULT CONSTRUCTOR
    public Driver() {}

    // PARAMETERIZED CONSTRUCTOR
    public Driver(long id, String name, String email, String password, String phone,
                  String licenseNumber, double rating, int totalTrips,
                  String status, String location, LocalDateTime createdAt) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.phone = phone;
        this.licenseNumber = licenseNumber;
        this.rating = rating;
        this.totalTrips = totalTrips;
        this.status = status;
        this.location = location;
        this.createdAt = createdAt;
    }

    // GETTERS & SETTERS

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getLicenseNumber() { return licenseNumber; }
    public void setLicenseNumber(String licenseNumber) { this.licenseNumber = licenseNumber; }

    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }

    public int getTotalTrips() { return totalTrips; }
    public void setTotalTrips(int totalTrips) { this.totalTrips = totalTrips; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    // toString
    @Override
    public String toString() {
        return "Driver{id=" + id + ", name='" + name + "', email='" + email + "'}";
    }
}