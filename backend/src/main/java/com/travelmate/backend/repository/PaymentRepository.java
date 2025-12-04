package com.travelmate.backend.repository;

import com.travelmate.backend.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    long countByStatus(String status); // For dashboard use
}
