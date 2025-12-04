package com.travelmate.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.travelmate.backend.entity.Offer;

public interface OfferRepository extends JpaRepository<Offer, Long> {
}

