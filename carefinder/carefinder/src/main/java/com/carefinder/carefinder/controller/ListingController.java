package com.carefinder.carefinder.controller;

import com.carefinder.carefinder.model.Creche;
import com.carefinder.carefinder.model.Nanny;
import com.carefinder.carefinder.repository.CrecheRepository;
import com.carefinder.carefinder.repository.NannyRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ListingController {

    private final CrecheRepository crecheRepo;
    private final NannyRepository nannyRepo;

    public ListingController(CrecheRepository crecheRepo, NannyRepository nannyRepo) {
        this.crecheRepo = crecheRepo;
        this.nannyRepo = nannyRepo;
    }

    @PostMapping("/creches")
    public ResponseEntity<?> createCreche(@RequestBody Creche c) {
        // basic validation example
        if (c.getName() == null || c.getCity() == null) {
            return ResponseEntity.badRequest().body("Name and City required");
        }
        Creche saved = crecheRepo.save(c);
        return ResponseEntity.ok(saved);
    }

    @PostMapping("/nannies")
    public ResponseEntity<?> createNanny(@RequestBody Nanny n) {
        if (n.getName() == null || n.getCity() == null) {
            return ResponseEntity.badRequest().body("Name and City required");
        }
        Nanny saved = nannyRepo.save(n);
        return ResponseEntity.ok(saved);
    }
}
