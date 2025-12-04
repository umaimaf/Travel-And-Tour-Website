package com.travelmate.backend.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;

@Entity
@Table(name = "OFFERS")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Offer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String discountType; // PERCENT / FLAT
    private Double discountValue;

    private String status; // ACTIVE / INACTIVE

    private LocalDate startDate;
    private LocalDate endDate;

    @ManyToMany
    @JoinTable(
            name = "OFFER_PACKAGE_LINK",
            joinColumns = @JoinColumn(name = "OFFER_ID"),
            inverseJoinColumns = @JoinColumn(name = "PACKAGE_ID")
    )
    private List<TravelPackage> packages = new ArrayList<>();
}
