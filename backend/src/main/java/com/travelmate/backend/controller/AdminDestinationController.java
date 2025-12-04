package com.travelmate.backend.controller;

import com.travelmate.backend.entity.Destination;
import com.travelmate.backend.service.DestinationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/destinations")
public class AdminDestinationController {

    private final DestinationService service;

    public AdminDestinationController(DestinationService service) {
        this.service = service;
    }

    @GetMapping
    public String listDestinations(Model model) {
        model.addAttribute("destinations", service.getAll());
        return "admin/destinations";
    }

    @GetMapping("/add")
    public String addDestination(Model model) {
        model.addAttribute("destination", new Destination());
        return "admin/destination-form";
    }

    @GetMapping("/edit/{id}")
    public String editDestination(@PathVariable Long id, Model model) {
        Destination destination = service.getById(id);
        if (destination == null) {
            return "redirect:/admin/destinations";
        }
        model.addAttribute("destination", destination);
        return "admin/destination-form";
    }

    @PostMapping("/save")
    public String saveDestination(@ModelAttribute("destination") Destination destination) {
        service.save(destination);

        return "redirect:/admin/destinations";
    }

    @GetMapping("/delete/{id}")
    public String deleteDestination(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/admin/destinations";
    }
}
