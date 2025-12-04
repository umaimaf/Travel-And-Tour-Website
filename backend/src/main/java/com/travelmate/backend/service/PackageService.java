package com.travelmate.backend.service;

import com.travelmate.backend.entity.*;
import com.travelmate.backend.repository.PackageRepository;
import com.travelmate.backend.repository.OfferRepository;
import com.travelmate.backend.repository.HotelRepository;
import com.travelmate.backend.repository.TransportRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class PackageService {
    private final PackageRepository repo;
    private final HotelRepository hotelRepository;
    private final TransportRepository transportRepository;
    private final OfferRepository offerRepository;

    public List<TravelPackage> getAll() {
        return repo.findAll();
    }

    public TravelPackage getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public TravelPackage save(TravelPackage p) {
        return repo.save(p);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public void addImages(TravelPackage pkg, List<String> paths) {
        for (String p : paths) {
            PackageImage img = new PackageImage();
            img.setImagePath(p);
            img.setTravelPackage(pkg);
            pkg.getImages().add(img);
        }
        repo.save(pkg);
    }

    public void addHotelTransport(TravelPackage pkg, Long hotelId, Long transportId) {
        PackageLink link = new PackageLink();
        link.setTravelPackage(pkg);
        if (hotelId != null) {
            link.setHotel(hotelRepository.findById(hotelId).orElse(null));
        }
        if (transportId != null) {
            link.setTransport(transportRepository.findById(transportId).orElse(null));
        }
        pkg.getLinkedServices().add(link);
        repo.save(pkg);
    }

    public void applyOffers(TravelPackage pkg, List<Long> offerIds) {
        if (offerIds != null && !offerIds.isEmpty()) {
            pkg.setOffers(offerRepository.findAllById(offerIds));
            repo.save(pkg);
        }
    }

    public List<TravelPackage> searchByTitle(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return repo.findAll();
        }
        return repo.findByTitleContainingIgnoreCase(keyword);
    }


}
