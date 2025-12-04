package com.travelmate.backend.controller;

import com.travelmate.backend.entity.Payment;
import com.travelmate.backend.entity.UserBookingRequest;
import com.travelmate.backend.repository.PaymentRepository;
import com.travelmate.backend.repository.UserBookingRequestRepository;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/payment")
public class PaymentController {

    private final PaymentRepository paymentRepo;
    private final UserBookingRequestRepository bookingRepo;

    public PaymentController(PaymentRepository paymentRepo, UserBookingRequestRepository bookingRepo) {
        this.paymentRepo = paymentRepo;
        this.bookingRepo = bookingRepo;
    }

    @PostMapping("/confirm")
    public String confirmPayment(@RequestParam Long bookingId) {

        UserBookingRequest req = bookingRepo.findById(bookingId).orElse(null);
        if (req == null) return "redirect:/error";

        Payment p = new Payment();
        p.setBookingRequest(req);
        p.setUserId(req.getUserId());      // ★ FIXED: Add user ID
        p.setAmount(req.getTotalAmount());
        p.setStatus("Paid");

        paymentRepo.save(p);

        // Update booking status
        req.setStatus("Approved");
        bookingRepo.save(req);

        return "redirect:/payment/success";
    }

    @GetMapping("/success")
    public String paymentSuccess() {
        return "user/payment-success";
    }
}

