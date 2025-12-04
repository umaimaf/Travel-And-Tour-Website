package com.travelmate.backend.controller;

import com.travelmate.backend.service.BookingService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/bookings")
public class AdminBookingController {

    private final BookingService bookingService;

    public AdminBookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("bookings", bookingService.getAll());
        return "admin/bookings"; // table page
    }

    @GetMapping("/approve/{id}")
    public String approve(@PathVariable Long id) {
        bookingService.approve(id);
        return "redirect:/admin/bookings";
    }

    @GetMapping("/reject/{id}")
    public String reject(@PathVariable Long id) {
        bookingService.reject(id);
        return "redirect:/admin/bookings";
    }
}
