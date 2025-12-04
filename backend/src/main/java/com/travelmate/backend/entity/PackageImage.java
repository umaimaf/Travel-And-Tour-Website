package com.travelmate.backend.entity;

import jakarta.persistence.*;
import lombok.*;
@Entity
@Table(name = "PACKAGE_IMAGES")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PackageImage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String imagePath;

    @ManyToOne
    @JoinColumn(name = "PACKAGE_ID")
    private TravelPackage travelPackage;
}
