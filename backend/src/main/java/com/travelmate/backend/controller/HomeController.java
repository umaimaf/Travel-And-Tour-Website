package com.travelmate.backend.controller;

import com.travelmate.backend.repository.PackageRepository;
import com.travelmate.backend.repository.UserBookingRequestRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import jakarta.servlet.http.HttpSession;
import java.util.List;

@Controller
public class HomeController {

    private final PackageRepository packageRepository;
    private final UserBookingRequestRepository userBookingRequestRepository;

    public HomeController(PackageRepository packageRepository,
                          UserBookingRequestRepository userBookingRequestRepository) {
        this.packageRepository = packageRepository;
        this.userBookingRequestRepository = userBookingRequestRepository;
    }

    @GetMapping("/")
    public String showHomePage(Model model) {
        model.addAttribute("packages", packageRepository.findAll());
        return "user/home";

    }
    public String home(HttpSession session) {
        System.out.println("🏠 HOME PAGE — SESSION CHECK:");
        System.out.println("Session ID = " + session.getId());
        System.out.println("session.user = " + session.getAttribute("user"));
        return "home";
    }

    @GetMapping("/contact")
    public String contactPage() {
        return "user/contact";
    }
}
