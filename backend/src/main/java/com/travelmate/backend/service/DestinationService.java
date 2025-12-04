package com.travelmate.backend.service;

import com.travelmate.backend.entity.Destination;
import com.travelmate.backend.repository.DestinationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DestinationService {

    private final DestinationRepository repo;

    public DestinationService(DestinationRepository repo) {
        this.repo = repo;
    }

    public List<Destination> getAll() {
        return repo.findAll();
    }

    public Destination getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public void save(Destination destination) {
        repo.save(destination);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}

