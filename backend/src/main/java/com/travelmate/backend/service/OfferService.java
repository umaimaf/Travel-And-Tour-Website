package com.travelmate.backend.service;

import com.travelmate.backend.entity.Offer;
import com.travelmate.backend.entity.TravelPackage;
import com.travelmate.backend.repository.OfferRepository;
import com.travelmate.backend.repository.PackageRepository;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
@Service
public class OfferService {

    private final OfferRepository repo;
    private final PackageRepository packageRepo;

    public OfferService(OfferRepository repo, PackageRepository packageRepo) {
        this.repo = repo;
        this.packageRepo = packageRepo;
    }

    public List<Offer> getAll() {
        return repo.findAll();
    }

    public Offer getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Offer save(Offer offer, List<Long> packageIds) {

        if (packageIds != null && !packageIds.isEmpty()) {
            List<TravelPackage> pkgs = packageRepo.findAllById(packageIds);
            offer.setPackages(pkgs);
        } else {
            offer.setPackages(new ArrayList<>());
        }

        return repo.save(offer);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
