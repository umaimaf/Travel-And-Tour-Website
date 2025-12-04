package com.travelmate.backend.repository;

import com.travelmate.backend.entity.Transport;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TransportRepository extends JpaRepository<Transport, Long> {
    List<Transport> findByDestination_NameContainingIgnoreCase(String name);
    List<Transport> findByDestinationId(Long destinationId);
}
