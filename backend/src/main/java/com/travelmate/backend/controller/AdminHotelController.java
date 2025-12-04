package com.travelmate.backend.controller;

import com.travelmate.backend.entity.Hotel;
import com.travelmate.backend.service.HotelService;
import com.travelmate.backend.service.DestinationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/hotels")
public class AdminHotelController {

    private final HotelService service;
    private final DestinationService destinationService;

    public AdminHotelController(HotelService service, DestinationService destinationService) {
        this.service = service;
        this.destinationService = destinationService;
    }

    // LIST + SEARCH
    @GetMapping
    public String list(
            @RequestParam(required = false) String location,
            Model model
    ) {
        model.addAttribute("hotels", service.searchByLocation(location));
        model.addAttribute("location", location);

        return "admin/hotels";
    }

    // ADD FORM
    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("hotel", new Hotel());
        model.addAttribute("destinations", destinationService.getAll());
        return "admin/hotel-form";
    }

    // EDIT FORM
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("hotel", service.getById(id));
        model.addAttribute("destinations", destinationService.getAll());
        return "admin/hotel-form";
    }

    // SAVE
    @PostMapping("/save")
    public String save(@ModelAttribute Hotel hotel) {
        service.save(hotel);
        return "redirect:/admin/hotels";
    }

    // DELETE
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/admin/hotels";
    }
}
