package com.travelmate.backend.repository;

import com.travelmate.backend.entity.TravelPackage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PackageRepository extends JpaRepository<TravelPackage, Long> {
    List<TravelPackage> findByTitleContainingIgnoreCase(String keyword);

    @Query("""
    SELECT p FROM TravelPackage p
    WHERE (:destination IS NULL OR p.destination.name = :destination)
    AND (:minPrice IS NULL OR p.price >= :minPrice)
    AND (:maxPrice IS NULL OR p.price <= :maxPrice)
    AND (:minDays IS NULL OR p.days >= :minDays)
    AND (:maxDays IS NULL OR p.days <= :maxDays)
""")
    List<TravelPackage> searchPackages(String destination, Double minPrice, Double maxPrice, Integer minDays, Integer maxDays);

}


