package com.travelmate.backend.controller;

import com.travelmate.backend.entity.TravelPackage;
import com.travelmate.backend.entity.User;
import com.travelmate.backend.entity.UserBookingRequest;
import com.travelmate.backend.service.BankAccountService;
import com.travelmate.backend.repository.PackageRepository;
import com.travelmate.backend.repository.DestinationRepository;
import com.travelmate.backend.repository.UserBookingRequestRepository;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.sql.Date;
import java.util.List;

@Controller
@RequestMapping("/packages")
public class PackageController {

    private final PackageRepository packageRepository;
    private final DestinationRepository destinationRepository;
    private final UserBookingRequestRepository bookingRepo;
    private final BankAccountService bankAccountService;

    public PackageController(PackageRepository packageRepository,
                             DestinationRepository destinationRepository,
                             UserBookingRequestRepository bookingRepo,
                             BankAccountService bankAccountService) {

        this.packageRepository = packageRepository;
        this.destinationRepository = destinationRepository;
        this.bookingRepo = bookingRepo;
        this.bankAccountService = bankAccountService;
    }

    @GetMapping
    public String listPackages(@RequestParam(required = false) String destination,
                               @RequestParam(required = false) Double minPrice,
                               @RequestParam(required = false) Double maxPrice,
                               @RequestParam(required = false) Integer minDays,
                               @RequestParam(required = false) Integer maxDays,
                               Model model) {

        List<TravelPackage> packages = packageRepository.searchPackages(
                destination, minPrice, maxPrice, minDays, maxDays
        );

        model.addAttribute("packages", packages);
        model.addAttribute("destinations", destinationRepository.findAll());
        return "user/packages";
    }

    @GetMapping("/{id}")
    public String packageDetails(@PathVariable Long id, Model model) {
        TravelPackage travelPackage = packageRepository.findById(id).orElse(null);
        model.addAttribute("package", travelPackage);
        return "user/package-details";
    }

    @GetMapping("/{id}/book")
    public String bookPackage(@PathVariable Long id, HttpSession session, Model model) {

        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/user/login";

        TravelPackage pkg = packageRepository.findById(id).orElse(null);
        model.addAttribute("package", pkg);

        return "user/book-package-form";
    }

    @PostMapping("/book")
    public String submitBooking(@RequestParam Long packageId,
                                @RequestParam String startDate,
                                @RequestParam String endDate,
                                @RequestParam Integer travelers,
                                HttpSession session,
                                Model model) {

        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/user/login";

        TravelPackage pkg = packageRepository.findById(packageId).orElse(null);

        UserBookingRequest req = new UserBookingRequest();
        req.setUserId(user.getId());
        req.setTravelPackage(pkg);
        req.setStartDate(Date.valueOf(startDate));
        req.setEndDate(Date.valueOf(endDate));
        req.setTravelers(travelers);
        req.setStatus("Pending");

        req.setTotalAmount(pkg.getPrice() * travelers);

        UserBookingRequest saved = bookingRepo.save(req);

        model.addAttribute("booking", saved);
        model.addAttribute("bank", bankAccountService.getActiveAccount());

        return "user/payment-page";
    }
}
