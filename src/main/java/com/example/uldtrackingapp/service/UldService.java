package com.example.uldtrackingapp.service;

import com.example.uldtrackingapp.model.Uld;
import com.example.uldtrackingapp.repository.UldRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UldService {
    private final UldRepository repository;

    public UldService(UldRepository repository) {
        this.repository = repository;
    }

    public List<Uld> findAll() {
        return repository.findAll();
    }

    public Optional<Uld> findById(String id) {
        return repository.findById(id);
    }

    public Uld save(Uld uld) {
        return repository.save(uld);
    }
}
