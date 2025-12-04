package com.travelmate.backend.controller;

import com.travelmate.backend.entity.Transport;
import com.travelmate.backend.service.TransportService;
import com.travelmate.backend.service.DestinationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/transport")
public class AdminTransportController {

    private final TransportService service;
    private final DestinationService destinationService;

    public AdminTransportController(TransportService service, DestinationService destinationService) {
        this.service = service;
        this.destinationService = destinationService;
    }

    // LIST + SEARCH
    @GetMapping
    public String list(
            @RequestParam(required = false) String location,
            Model model
    ) {
        model.addAttribute("transportList", service.searchByLocation(location));
        model.addAttribute("location", location);

        return "admin/transport";
    }

    // ADD FORM
    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("transport", new Transport());
        model.addAttribute("destinations", destinationService.getAll());
        return "admin/transport-form";
    }

    // EDIT FORM
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("transport", service.getById(id));
        model.addAttribute("destinations", destinationService.getAll());
        return "admin/transport-form";
    }

    // SAVE
    @PostMapping("/save")
    public String save(@ModelAttribute Transport transport) {
        service.save(transport);
        return "redirect:/admin/transport";
    }

    // DELETE
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/admin/transport";
    }
}

