package com.carefinder.carefinder.controller;

import org.springframework.web.bind.annotation.*;
import com.carefinder.carefinder.repository.ProviderRepository;
import com.carefinder.carefinder.model.Provider;
import java.util.List;


@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/providers")
public class ProviderController {

    private final ProviderRepository repo;

    public ProviderController(ProviderRepository repo) {
        this.repo = repo;
    }

    // GET /api/providers?location=Menlyn
    @GetMapping
    public List<Provider> search(@RequestParam(required = false) String location) {
        if (location == null || location.trim().isEmpty()) {
            return repo.findAll();
        }
        return repo.findBySuburbContainingIgnoreCaseOrAddressContainingIgnoreCaseOrNameContainingIgnoreCase(location, location, location);
    }

    // GET single provider
    @GetMapping("/{id}")
    public Provider getById(@PathVariable Long id) {
        return repo.findById(id).orElse(null);
    }

    // simple create endpoint (for admin/demo)
    @PostMapping
    public Provider create(@RequestBody Provider p) {
        p.setProviderId(null);
        return repo.save(p);
    }
}
