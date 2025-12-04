package com.travelmate.backend.controller;

import com.travelmate.backend.entity.Hotel;
import com.travelmate.backend.entity.Transport;
import com.travelmate.backend.entity.TravelPackage;
import com.travelmate.backend.service.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/admin/packages")
public class AdminPackageController {

    private final PackageService packageService;
    private final DestinationService destinationService;
    private final HotelService hotelService;
    private final TransportService transportService;
    private final OfferService offerService;

    public AdminPackageController(PackageService packageService,
                                  DestinationService destinationService,
                                  HotelService hotelService,
                                  TransportService transportService,
                                  OfferService offerService) {

        this.packageService = packageService;
        this.destinationService = destinationService;
        this.hotelService = hotelService;
        this.transportService = transportService;
        this.offerService = offerService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("packages", packageService.getAll());
        return "admin/packages";
    }

    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("package", new TravelPackage());
        model.addAttribute("destinations", destinationService.getAll());
        model.addAttribute("hotels", new ArrayList<>());   // empty initially
        model.addAttribute("transports", new ArrayList<>());
        model.addAttribute("offers", offerService.getAll());
        return "admin/package-form";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        TravelPackage travelPackage = packageService.getById(id);

        Long destId = travelPackage.getDestination() != null
                ? travelPackage.getDestination().getId()
                : null;

        model.addAttribute("package", travelPackage);
        model.addAttribute("destinations", destinationService.getAll());

        // Load dependent dropdowns
        model.addAttribute("hotels",
                destId != null ? hotelService.getByDestination(destId) : new ArrayList<>());
        model.addAttribute("transports",
                destId != null ? transportService.getByDestination(destId) : new ArrayList<>());

        model.addAttribute("offers", offerService.getAll());
        return "admin/package-form";
    }

    @GetMapping("/hotels/by-destination/{destinationId}")
    @ResponseBody
    public List<Hotel> getHotelsByDestination(@PathVariable Long destinationId) {
        return hotelService.getByDestination(destinationId);
    }

    @GetMapping("/transports/by-destination/{destinationId}")
    @ResponseBody
    public List<Transport> getTransportsByDestination(@PathVariable Long destinationId) {
        return transportService.getByDestination(destinationId);
    }

    @PostMapping("/save")
    public String save(
            @ModelAttribute("package") TravelPackage travelPackage,
            @RequestParam("hotelId") Long hotelId,
            @RequestParam("transportId") Long transportId,
            @RequestParam("imageNames") String imageNames,
            @RequestParam(value = "offerIds", required = false) List<Long> offerIds
    ) {
        TravelPackage saved = packageService.save(travelPackage);
        if (imageNames != null && !imageNames.trim().isEmpty()) {
            String[] names = imageNames.split(",");
            List<String> finalPaths = new ArrayList<>();
            for (String n : names) {
                n = n.trim();
                finalPaths.add("/images/destinations/" + n);
            }
            packageService.addImages(saved, finalPaths);
        }
        packageService.addHotelTransport(saved, hotelId, transportId);
        if (offerIds != null && !offerIds.isEmpty()) {
            packageService.applyOffers(saved, offerIds);
        }
        return "redirect:/admin/packages";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        packageService.delete(id);
        return "redirect:/admin/packages";
    }

    @GetMapping("/search")
    public String search(@RequestParam("keyword") String keyword, Model model) {

        List<TravelPackage> results = packageService.searchByTitle(keyword);

        model.addAttribute("packages", results);
        model.addAttribute("keyword", keyword);

        return "admin/packages";
    }

}
