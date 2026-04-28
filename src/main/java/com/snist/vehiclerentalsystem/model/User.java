package com.snist.vehiclerentalsystem.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private long id;

    @Column(nullable = false)
    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(name = "phone", nullable = false)
    private String phone;
    
    @Column(nullable = false)
    private String password;

    @Column(name = "has_license")
    private boolean hasLicense;
    
    
    @Column(name = "license_number")
    private String licenseNumber;

    @Column(nullable = false)
    private String role;

    @Column(nullable = false)
    private String status;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    // DEFAULT CONSTRUCTOR
    public User() {}

    // PARAMETERIZED CONSTRUCTOR
    public User(long id, String name, String email, String password, boolean hasLicense,
                String role, String status, LocalDateTime createdAt,String phone, String licenseNumber) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.hasLicense = hasLicense;
        this.role = role;
        this.status = status;
        this.createdAt = createdAt;
        this.phone = phone;
        this.licenseNumber = licenseNumber;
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
    
    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    public boolean isHasLicense() { return hasLicense; }
    public void setHasLicense(boolean hasLicense) { this.hasLicense = hasLicense; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    // toString
    @Override
    public String toString() {
        return "User{id=" + id + ", name='" + name + "', email='" + email + "'}";
    }
   
}