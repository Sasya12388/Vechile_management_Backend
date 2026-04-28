package com.snist.vehiclerentalsystem.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
public class Payment {

    // ================= PRIMARY KEY =================
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    // ================= RELATIONSHIP =================
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "booking_id", nullable = false)
    private Booking booking;

    // ================= DETAILS =================
    @Column(nullable = false)
    private double amount;

    @Column(name = "payment_method")
    private String paymentMethod; // CARD / UPI / CASH

    @Column(nullable = false)
    private String status; // PENDING / PAID / FAILED

    @Column(name = "payment_date")
    private LocalDateTime paymentDate;

    // ================= CONSTRUCTORS =================
    public Payment() {}

    public Payment(long id, Booking booking, double amount,
                   String paymentMethod, String status,
                   LocalDateTime paymentDate) {
        this.id = id;
        this.booking = booking;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.status = status;
        this.paymentDate = paymentDate;
    }

    // ================= GETTERS =================

    public long getId() { return id; }

    public Booking getBooking() { return booking; }

    public double getAmount() { return amount; }

    public String getPaymentMethod() { return paymentMethod; }

    public String getStatus() { return status; }

    public LocalDateTime getPaymentDate() { return paymentDate; }

    // ================= SETTERS =================

    public void setId(long id) { this.id = id; }

    public void setBooking(Booking booking) { this.booking = booking; }

    public void setAmount(double amount) { this.amount = amount; }

    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

    public void setStatus(String status) { this.status = status; }

    public void setPaymentDate(LocalDateTime paymentDate) { this.paymentDate = paymentDate; }

    // ================= toString =================

    @Override
    public String toString() {
        return "Payment{" +
                "id=" + id +
                ", booking=" + (booking != null ? booking.getId() : null) +
                ", amount=" + amount +
                ", status='" + status + '\'' +
                '}';
    }
}