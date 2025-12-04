package com.travelmate.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.travelmate.backend.entity.Destination;

public interface DestinationRepository extends JpaRepository<Destination, Long> {}
