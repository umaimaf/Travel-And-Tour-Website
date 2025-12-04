package com.travelmate.backend.repository;

import com.travelmate.backend.entity.UserBookingRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface UserBookingRequestRepository extends JpaRepository<UserBookingRequest, Long> {

    List<UserBookingRequest> findByUserId(Long userId);

    boolean existsByUserIdAndTravelPackageIdAndStatus(Long userId, Long packageId, String status);

    long countByStatus(String status);

    @Query(value = """
        WITH months AS (
            SELECT ADD_MONTHS(TRUNC(SYSDATE,'MM'), -5) + (LEVEL-1) AS m
            FROM dual CONNECT BY LEVEL <= 6
        )
        SELECT (
            SELECT COUNT(*) FROM USER_BOOKING_REQUESTS 
            WHERE TRUNC(DATE_REQUESTED,'MM') = TRUNC(m,'MM')
        )
        FROM months
        ORDER BY m
    """, nativeQuery = true)
    List<Integer> getMonthlyBookingCounts();
}

