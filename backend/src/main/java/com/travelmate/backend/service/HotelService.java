package com.travelmate.backend.service;

import com.travelmate.backend.entity.Hotel;
import com.travelmate.backend.repository.HotelRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HotelService {

    private final HotelRepository repo;

    public HotelService(HotelRepository repo) {
        this.repo = repo;
    }

    public List<Hotel> searchByLocation(String location) {
        if (location == null || location.isBlank()) return repo.findAll();
        return repo.findByLocationContainingIgnoreCase(location);
    }

    public List<Hotel> getAll() {
        return repo.findAll();
    }

    public Hotel getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public void save(Hotel hotel) {
        repo.save(hotel);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public List<Hotel> getByDestination(Long destinationId) {
        return repo.findByDestinationId(destinationId);
    }
}

