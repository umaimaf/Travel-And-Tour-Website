package com.travelmate.backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Entity
@Table(name = "USER_BOOKING_REQUESTS")
@Getter @Setter
public class UserBookingRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "booking_seq_gen")
    @SequenceGenerator(name = "booking_seq_gen", sequenceName = "BOOKING_SEQ", allocationSize = 1)
    private Long id;

    @Column(name = "USER_ID")
    private Long userId;

    @ManyToOne
    @JoinColumn(name = "PACKAGE_ID")
    private TravelPackage travelPackage;

    @Column(name = "START_DATE")
    private Date startDate;

    @Column(name = "END_DATE")
    private Date endDate;

    @Column(name = "TRAVELERS")
    private Integer travelers;

    @Column(name = "STATUS")
    private String status; // Pending / Approved / Rejected

    @Column(name = "TOTAL_AMOUNT")
    private Double totalAmount;

    @Column(name = "DATE_REQUESTED")
    private Date dateRequested;

    @PrePersist
    public void onCreate() {
        if (status == null) status = "Pending";
        if (dateRequested == null) dateRequested = new Date();
    }
}
