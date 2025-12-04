package com.travelmate.backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "HOTELS")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Hotel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String location;

    private Integer rating;

    @Column(name = "PRICE")
    private Double price;

    private String contact;

    @ManyToOne
    @JoinColumn(name = "DESTINATION_ID")
    private Destination destination;
}

