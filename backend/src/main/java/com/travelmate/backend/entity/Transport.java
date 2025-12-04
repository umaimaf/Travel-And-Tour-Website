package com.travelmate.backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "TRANSPORTS")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Transport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="VEHICLE_TYPE", nullable=false)
    private String vehicleType;

    @Column(name="SEATS")
    private Integer seats;

    @Column(name="DRIVER_NAME")
    private String driverName;

    @Column(name="CONTACT")
    private String contact;

    @ManyToOne
    @JoinColumn(name="DESTINATION_ID", nullable=false)
    private Destination destination;
}


