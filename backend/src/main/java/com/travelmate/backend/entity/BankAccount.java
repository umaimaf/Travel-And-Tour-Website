package com.travelmate.backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class BankAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String bankName;
    private String accountTitle;
    private String accountNumber;
    private String iban;
    private String branchCode;

    private boolean active = true;  // Only ONE should be active
}
