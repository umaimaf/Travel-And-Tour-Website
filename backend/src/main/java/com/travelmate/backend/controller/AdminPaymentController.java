package com.travelmate.backend.controller;

import com.travelmate.backend.service.PaymentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/payments")
public class AdminPaymentController {

    private final PaymentService service;

    public AdminPaymentController(PaymentService service) {
        this.service = service;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("payments", service.getAll());
        return "admin/payments";
    }

    @GetMapping("/paid/{id}")
    public String markPaid(@PathVariable Long id) {
        service.markAsPaid(id);
        return "redirect:/admin/payments";
    }

    @GetMapping("/refund/{id}")
    public String refund(@PathVariable Long id) {
        service.refund(id);
        return "redirect:/admin/payments";
    }
}
