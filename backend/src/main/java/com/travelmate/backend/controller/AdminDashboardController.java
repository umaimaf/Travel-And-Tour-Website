package com.travelmate.backend.controller;

import com.travelmate.backend.service.AdminDashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import jakarta.servlet.http.HttpSession;

@Controller
@RequiredArgsConstructor
public class AdminDashboardController {

    private final AdminDashboardService dashboardService;

    @GetMapping("/admin/dashboard")
    public String dashboard(Model model) {

        model.addAttribute("title", "Admin Dashboard");
        model.addAttribute("totalDestinations", dashboardService.countDestinations());
        model.addAttribute("totalPackages", dashboardService.countPackages());
        model.addAttribute("pendingBookings", dashboardService.countPendingBookings());
        model.addAttribute("pendingPayments", dashboardService.countPendingPayments());

        model.addAttribute("months", dashboardService.getMonths());
        model.addAttribute("monthlyBookingCounts", dashboardService.getMonthlyBookings());
        System.out.println("🛠 ADMIN DASHBOARD ACCESS");
        return "admin/dashboard";
    }
}
