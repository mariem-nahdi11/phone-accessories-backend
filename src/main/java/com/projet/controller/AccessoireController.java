package com.projet.controller;

import com.projet.model.Accessoire;
import com.projet.service.AccessoireService;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/accessoires")
public class AccessoireController {

    private final AccessoireService service;

    public AccessoireController(AccessoireService service) {
        this.service = service;
    }

    @GetMapping
    public List<Accessoire> getAll() { return service.findAll(); }

    @GetMapping("/{id}")
    public Accessoire getById(@PathVariable Long id) { return service.findById(id); }

    @PostMapping
    public ResponseEntity<Accessoire> create(@RequestBody Accessoire a) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(a));
    }

    @PutMapping("/{id}")
    public Accessoire update(@PathVariable Long id, @RequestBody Accessoire a) {
        return service.update(id, a);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}