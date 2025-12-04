package com.travelmate.backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "PACKAGE_SERVICES")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class PackageLink {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "PACKAGE_ID")
    private TravelPackage travelPackage;

    @ManyToOne
    @JoinColumn(name = "HOTEL_ID")
    private Hotel hotel;

    @ManyToOne
    @JoinColumn(name = "TRANSPORT_ID")
    private Transport transport;
}
