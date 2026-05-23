package com.projet.service;

import com.projet.model.Categorie;
import com.projet.repository.CategorieRepository;
import org.springframework.cache.annotation.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CategorieService {

    private final CategorieRepository repository;

    public CategorieService(CategorieRepository repository) {
        this.repository = repository;
    }

    @Cacheable("categories")
    public List<Categorie> findAll() { return repository.findAll(); }

    @Cacheable(value = "categories", key = "#id")
    public Categorie findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Catégorie non trouvée"));
    }

    @CacheEvict(value = "categories", allEntries = true)
    public Categorie save(Categorie c) { return repository.save(c); }

    @CacheEvict(value = "categories", allEntries = true)
    public Categorie update(Long id, Categorie c) {
        Categorie existing = findById(id);
        existing.setNom(c.getNom());
        existing.setDescription(c.getDescription());
        return repository.save(existing);
    }

    @CacheEvict(value = "categories", allEntries = true)
    public void delete(Long id) { repository.deleteById(id); }
}