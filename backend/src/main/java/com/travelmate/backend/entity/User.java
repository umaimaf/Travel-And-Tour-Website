package com.travelmate.backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.Date;

@Entity
@Table(name = "USERS")
@Getter
@Setter
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="FULL_NAME")
    private String fullName;

    @Column(name="EMAIL", unique = true)
    private String email;

    @Column(name="PASSWORD")
    private String password;

    @Column(name="CREATED_AT")
    private Date createdAt = new Date();
}
