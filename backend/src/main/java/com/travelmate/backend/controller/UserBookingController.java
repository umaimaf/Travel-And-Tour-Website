package com.travelmate.backend.controller;

import com.travelmate.backend.entity.User;
import com.travelmate.backend.entity.TravelPackage;
import com.travelmate.backend.entity.UserBookingRequest;
import com.travelmate.backend.service.BankAccountService;
import com.travelmate.backend.service.BookingService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.travelmate.backend.repository.PackageRepository;

import java.text.SimpleDateFormat;

@Controller
@RequestMapping("/user/bookings")
@RequiredArgsConstructor
public class UserBookingController {

    private final BookingService bookingService;
    private final PackageRepository packageRepo;
    private final BankAccountService bankService;   // ★ Added bank service

    /*---------------------------------------------------
        STEP 1: Show booking form
    ---------------------------------------------------*/
    @GetMapping("/book/{packageId}")
    public String showBookingForm(@PathVariable Long packageId, Model model, HttpSession session) {

        if (session.getAttribute("user") == null)
            return "redirect:/user/login";

        TravelPackage travelPackage = packageRepo.findById(packageId)
                .orElseThrow(() -> new RuntimeException("Package not found"));

        model.addAttribute("package", travelPackage);
        return "user/book-package-form";
    }

    /*---------------------------------------------------
        STEP 2: Create booking & go to payment page
    ---------------------------------------------------*/
    @PostMapping("/book")
    public String goToPaymentPage(
            @RequestParam Long packageId,
            @RequestParam String startDate,
            @RequestParam String endDate,
            @RequestParam Integer travelers,
            HttpSession session,
            Model model
    ) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/user/login";

        try {
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");

            // ★ Create booking BEFORE payment
            UserBookingRequest booking = bookingService.createAndReturnBooking(
                    user.getId(),
                    packageId,
                    df.parse(startDate),
                    df.parse(endDate),
                    travelers
            );

            // Send booking to payment page
            model.addAttribute("booking", booking);

            // Send bank info to payment page
            model.addAttribute("bank", bankService.getActiveAccount());

            return "user/payment-page";

        } catch (Exception e) {
            e.printStackTrace();
            return "redirect:/user/bookings/error";
        }
    }

    /*---------------------------------------------------
        IMPORTANT: Old /confirm removed (NOT needed)
    ---------------------------------------------------*/
    // ❌ This method caused flow issues → Removed

    /*---------------------------------------------------
        STEP 3: Booking history
    ---------------------------------------------------*/
    @GetMapping("/history")
    public String history(HttpSession session, Model model) {

        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/user/login";

        model.addAttribute("bookings",
                bookingService.getUserBookings(user.getId())
        );

        return "user/booking-history";
    }

    @GetMapping
    public String defaultBookingsRedirect() {
        return "redirect:/user/bookings/history";
    }
}
