package com.travelmate.backend.repository;
import java.util.List;
import com.travelmate.backend.entity.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HotelRepository extends JpaRepository<Hotel, Long> {
    List<Hotel> findByLocationContainingIgnoreCase(String location);
    List<Hotel> findByDestinationId(Long destinationId);
}
