package com.travelmate.backend.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "PACKAGES")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TravelPackage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private Double price;

    private Integer days;

    @Column(length = 5000)
    private String itinerary;

    @ManyToOne
    @JoinColumn(name = "DESTINATION_ID")
    private Destination destination;

    @OneToMany(mappedBy = "travelPackage", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PackageImage> images = new ArrayList<>();

    @OneToMany(mappedBy = "travelPackage", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PackageLink> linkedServices = new ArrayList<>();

    @ManyToMany
    @JoinTable(
            name = "OFFER_PACKAGE_LINK",
            joinColumns = @JoinColumn(name = "PACKAGE_ID"),
            inverseJoinColumns = @JoinColumn(name = "OFFER_ID")
    )
    private List<Offer> offers = new ArrayList<>();
}

