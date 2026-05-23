package com.projet.service;

import com.projet.model.Marque;
import com.projet.repository.MarqueRepository;
import org.springframework.cache.annotation.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MarqueService {

    private final MarqueRepository repository;

    public MarqueService(MarqueRepository repository) {
        this.repository = repository;
    }

    @Cacheable("marques")
    public List<Marque> findAll() { return repository.findAll(); }

    @Cacheable(value = "marques", key = "#id")
    public Marque findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Marque non trouvée"));
    }

    @CacheEvict(value = "marques", allEntries = true)
    public Marque save(Marque m) { return repository.save(m); }

    @CacheEvict(value = "marques", allEntries = true)
    public Marque update(Long id, Marque m) {
        Marque existing = findById(id);
        existing.setNom(m.getNom());
        existing.setDescription(m.getDescription());
        existing.setPaysOrigine(m.getPaysOrigine());
        return repository.save(existing);
    }

    @CacheEvict(value = "marques", allEntries = true)
    public void delete(Long id) { repository.deleteById(id); }
}