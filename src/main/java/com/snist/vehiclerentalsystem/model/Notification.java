package com.snist.vehiclerentalsystem.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
public class Notification {

    // ================= PRIMARY KEY =================
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    // ================= RELATIONSHIP =================
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // ================= DETAILS =================
    @Column(nullable = false)
    private String message;

    private String type; // BOOKING / PAYMENT / REMINDER

    @Column(name = "is_read")
    private boolean isRead;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    // ================= CONSTRUCTORS =================
    public Notification() {}

    public Notification(long id, User user, String message, String type,
                        boolean isRead, LocalDateTime createdAt) {
        this.id = id;
        this.user = user;
        this.message = message;
        this.type = type;
        this.isRead = isRead;
        this.createdAt = createdAt;
    }

    // ================= GETTERS =================

    public long getId() { return id; }

    public User getUser() { return user; }

    public String getMessage() { return message; }

    public String getType() { return type; }

    public boolean isRead() { return isRead; }

    public LocalDateTime getCreatedAt() { return createdAt; }

    // ================= SETTERS =================

    public void setId(long id) { this.id = id; }

    public void setUser(User user) { this.user = user; }

    public void setMessage(String message) { this.message = message; }

    public void setType(String type) { this.type = type; }

    public void setRead(boolean isRead) { this.isRead = isRead; }

    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    // ================= toString =================

    @Override
    public String toString() {
        return "Notification{" +
                "id=" + id +
                ", user=" + (user != null ? user.getId() : null) +
                ", message='" + message + '\'' +
                ", type='" + type + '\'' +
                ", isRead=" + isRead +
                ", createdAt=" + createdAt +
                '}';
    }
}