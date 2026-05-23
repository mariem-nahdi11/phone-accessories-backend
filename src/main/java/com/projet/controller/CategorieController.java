package com.projet.controller;

import com.projet.model.Categorie;
import com.projet.service.CategorieService;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategorieController {

    private final CategorieService service;

    public CategorieController(CategorieService service) {
        this.service = service;
    }

    @GetMapping
    public List<Categorie> getAll() { return service.findAll(); }

    @GetMapping("/{id}")
    public Categorie getById(@PathVariable Long id) { return service.findById(id); }

    @PostMapping
    public ResponseEntity<Categorie> create(@RequestBody Categorie c) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(c));
    }

    @PutMapping("/{id}")
    public Categorie update(@PathVariable Long id, @RequestBody Categorie c) {
        return service.update(id, c);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}