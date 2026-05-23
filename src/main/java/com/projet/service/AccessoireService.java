package com.projet.service;

import com.projet.model.Accessoire;
import com.projet.repository.AccessoireRepository;
import org.springframework.cache.annotation.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AccessoireService {

    private final AccessoireRepository repository;

    public AccessoireService(AccessoireRepository repository) {
        this.repository = repository;
    }

    @Cacheable("accessoires")
    public List<Accessoire> findAll() { return repository.findAll(); }

    @Cacheable(value = "accessoires", key = "#id")
    public Accessoire findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Accessoire non trouvé"));
    }

    @CacheEvict(value = "accessoires", allEntries = true)
    public Accessoire save(Accessoire a) { return repository.save(a); }

    @CacheEvict(value = "accessoires", allEntries = true)
    public Accessoire update(Long id, Accessoire a) {
        Accessoire existing = findById(id);
        existing.setNom(a.getNom());
        existing.setPrix(a.getPrix());
        existing.setStock(a.getStock());
        existing.setType(a.getType());
        existing.setDescription(a.getDescription());
        existing.setMarque(a.getMarque());
        existing.setCategorie(a.getCategorie());
        return repository.save(existing);
    }

    @CacheEvict(value = "accessoires", allEntries = true)
    public void delete(Long id) { repository.deleteById(id); }
}