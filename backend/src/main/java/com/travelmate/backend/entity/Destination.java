package com.travelmate.backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "DESTINATIONS")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Destination {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "dest_seq")
    @SequenceGenerator(name = "dest_seq", sequenceName = "DESTINATIONS_SEQ", allocationSize = 1)
    @Column(name = "ID")
    private Long id;

    @Column(name = "NAME", length = 100)
    private String name;

    @Column(name = "COUNTRY", length = 50)
    private String country;

    @Column(name = "IMAGE", length = 255)
    private String image;
}
