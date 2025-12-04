package com.travelmate.backend.service;

import com.travelmate.backend.entity.TravelPackage;
import com.travelmate.backend.entity.UserBookingRequest;
import com.travelmate.backend.repository.PackageRepository;
import com.travelmate.backend.repository.UserBookingRequestRepository;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class BookingService {

    private final UserBookingRequestRepository bookingRepo;
    private final PackageRepository packageRepo;

    public BookingService(UserBookingRequestRepository bookingRepo,
                          PackageRepository packageRepo) {
        this.bookingRepo = bookingRepo;
        this.packageRepo = packageRepo;
    }

    /*-----------------------------------------------------
        OLD METHOD (still kept for compatibility)
    ------------------------------------------------------*/
    public void createBooking(Long userId,
                              Long packageId,
                              Date startDate,
                              Date endDate,
                              Integer travelers) {

        TravelPackage travelPackage = packageRepo.findById(packageId).orElse(null);
        if (travelPackage == null) return;

        UserBookingRequest booking = new UserBookingRequest();
        booking.setUserId(userId);
        booking.setTravelPackage(travelPackage);
        booking.setStartDate(startDate);
        booking.setEndDate(endDate);
        booking.setTravelers(travelers);
        booking.setStatus("Pending");

        double total = travelPackage.getPrice() * travelers;
        booking.setTotalAmount(total);

        bookingRepo.save(booking);
    }

    /*-----------------------------------------------------
        ★ NEW METHOD — REQUIRED FOR PAYMENT FLOW
        Creates booking & RETURNS it
    ------------------------------------------------------*/
    public UserBookingRequest createAndReturnBooking(Long userId,
                                                     Long packageId,
                                                     Date startDate,
                                                     Date endDate,
                                                     Integer travelers) {

        TravelPackage travelPackage = packageRepo.findById(packageId).orElse(null);
        if (travelPackage == null) return null;

        UserBookingRequest booking = new UserBookingRequest();
        booking.setUserId(userId);
        booking.setTravelPackage(travelPackage);
        booking.setStartDate(startDate);
        booking.setEndDate(endDate);
        booking.setTravelers(travelers);
        booking.setStatus("Pending");

        double total = travelPackage.getPrice() * travelers;
        booking.setTotalAmount(total);

        // ★ Return the saved record
        return bookingRepo.save(booking);
    }

    /*-----------------------------------------------------
        USER BOOKING LIST
    ------------------------------------------------------*/
    public List<UserBookingRequest> getUserBookings(Long userId) {
        return bookingRepo.findByUserId(userId);
    }

    /*-----------------------------------------------------
        USED BY ADMIN & FEEDBACK
    ------------------------------------------------------*/
    public UserBookingRequest getById(Long id) {
        return bookingRepo.findById(id).orElse(null);
    }

    public List<UserBookingRequest> getAll() {
        return bookingRepo.findAll();
    }

    public void approve(Long id) {
        UserBookingRequest req = getById(id);
        if (req != null) {
            req.setStatus("Approved");
            bookingRepo.save(req);
        }
    }

    public void reject(Long id) {
        UserBookingRequest req = getById(id);
        if (req != null) {
            req.setStatus("Rejected");
            bookingRepo.save(req);
        }
    }
}
