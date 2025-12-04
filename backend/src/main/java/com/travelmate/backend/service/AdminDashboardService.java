package com.travelmate.backend.service;

import com.travelmate.backend.repository.UserBookingRequestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.travelmate.backend.repository.DestinationRepository;
import com.travelmate.backend.repository.PackageRepository;
import com.travelmate.backend.repository.PaymentRepository;

import java.util.Arrays;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminDashboardService {

    private final DestinationRepository destinationRepository;
    private final PackageRepository packageRepository;
    private final UserBookingRequestRepository bookingRepository;
    private final PaymentRepository paymentRepository;

    public long countDestinations() {
        return destinationRepository.count();
    }

    public long countPackages() {
        return packageRepository.count();
    }

    public long countPendingBookings() {
        return bookingRepository.countByStatus("Pending");
    }

    public long countPendingPayments() {
        return paymentRepository.countByStatus("Pending");
    }

    public List<String> getMonths() {
        return Arrays.asList("Jan", "Feb", "Mar", "Apr", "May", "Jun");
    }

    public List<Integer> getMonthlyBookings() {
        List<Integer> data = bookingRepository.getMonthlyBookingCounts();

        // If there are no bookings, return zeros
        if (data == null || data.isEmpty()) {
            return Arrays.asList(0, 0, 0, 0, 0, 0);
        }

        return data;
    }

}
