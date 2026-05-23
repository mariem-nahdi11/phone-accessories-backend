package com.projet.controller;

import com.projet.model.Marque;
import com.projet.service.MarqueService;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/marques")
public class MarqueController {

    private final MarqueService service;

    public MarqueController(MarqueService service) {
        this.service = service;
    }

    @GetMapping
    public List<Marque> getAll() { return service.findAll(); }

    @GetMapping("/{id}")
    public Marque getById(@PathVariable Long id) { return service.findById(id); }

    @PostMapping
    public ResponseEntity<Marque> create(@RequestBody Marque m) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(m));
    }

    @PutMapping("/{id}")
    public Marque update(@PathVariable Long id, @RequestBody Marque m) {
        return service.update(id, m);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}