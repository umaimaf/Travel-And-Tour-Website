package com.travelmate.backend.controller;

import com.travelmate.backend.entity.Offer;
import com.travelmate.backend.service.OfferService;
import com.travelmate.backend.service.PackageService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/admin/offers")
public class AdminOfferController {

    private final OfferService offerService;
    private final PackageService packageService;

    public AdminOfferController(OfferService offerService, PackageService packageService) {
        this.offerService = offerService;
        this.packageService = packageService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("offers", offerService.getAll());
        return "admin/offers";
    }

    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("offer", new Offer());
        model.addAttribute("packages", packageService.getAll());
        return "admin/offer-form";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Offer offer = offerService.getById(id);
        model.addAttribute("offer", offer);
        model.addAttribute("packages", packageService.getAll());
        return "admin/offer-form";
    }

    @PostMapping("/save")
    public String save(
            @ModelAttribute Offer offer,
            @RequestParam(value = "packageIds", required = false) List<Long> packageIds
    ) {
        offerService.save(offer, packageIds);
        return "redirect:/admin/offers";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        offerService.delete(id);
        return "redirect:/admin/offers";
    }
}
