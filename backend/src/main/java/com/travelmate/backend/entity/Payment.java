package com.travelmate.backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Entity
@Table(name = "PAYMENTS")
@Getter @Setter
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Each payment is linked to ONE UserBookingRequest
    @ManyToOne
    @JoinColumn(name = "REQUEST_ID")   // column in your DB
    private UserBookingRequest bookingRequest;

    @Column(name = "USER_ID")
    private Long userId;

    private Double amount;

    private String status;   // Pending / Paid / Refunded

    @Column(name = "PAYMENT_DATE")
    private Date paymentDate;

    @PrePersist
    public void onCreate() {
        if (paymentDate == null) {
            paymentDate = new Date();
        }
        if (status == null) {
            status = "Paid";
        }
    }
}
