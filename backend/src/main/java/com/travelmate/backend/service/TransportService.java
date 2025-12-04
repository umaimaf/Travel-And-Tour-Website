package com.travelmate.backend.service;

import com.travelmate.backend.entity.Transport;
import com.travelmate.backend.repository.TransportRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransportService {

    private final TransportRepository repo;

    public TransportService(TransportRepository repo) {
        this.repo = repo;
    }

    public List<Transport> getAll() {
        return repo.findAll();
    }
    public List<Transport> searchByLocation(String location) {
        if (location == null || location.isBlank()) return repo.findAll();
        return repo.findByDestination_NameContainingIgnoreCase(location);

    }

    public Transport getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public void save(Transport t) {
        repo.save(t);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public List<Transport> getByDestination(Long destinationId) {
        return repo.findByDestinationId(destinationId); // Use your existing function
    }

}

