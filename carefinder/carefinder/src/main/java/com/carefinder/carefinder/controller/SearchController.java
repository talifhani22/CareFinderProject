package com.carefinder.carefinder.controller;

import com.carefinder.carefinder.model.Creche;
import com.carefinder.carefinder.model.Nanny;
import com.carefinder.carefinder.repository.CrecheRepository;
import com.carefinder.carefinder.repository.NannyRepository;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class SearchController {


    private final CrecheRepository crecheRepo;
    private final NannyRepository nannyRepo;

    public SearchController(CrecheRepository crecheRepo, NannyRepository nannyRepo) {
        this.crecheRepo = crecheRepo;
        this.nannyRepo = nannyRepo;
    }

    // /api/search?type=creche|nanny&city=...&province=...&category=...
    @GetMapping("/search")
    public List<Map<String,Object>> search(@RequestParam(required = false) String type,
                                           @RequestParam(required = false) String city,
                                           @RequestParam(required = false) String province,
                                           @RequestParam(required = false) String category) {

        List<Map<String,Object>> out = new ArrayList<>();

        if (type == null || type.isEmpty() || type.equalsIgnoreCase("creche")) {
            List<Creche> creches = crecheRepo.search(
                    (city == null || city.isBlank()) ? null : city,
                    (province == null || province.isBlank()) ? null : province,
                    (category == null || category.isBlank()) ? null : category
            );
            creches.forEach(c -> out.add(Map.of("type","creche","item", c)));
        }

        if (type == null || type.isEmpty() || type.equalsIgnoreCase("nanny")) {
            List<Nanny> nannies = nannyRepo.searchByCity(
                    (city == null || city.isBlank()) ? null : city,
                    (province == null || province.isBlank()) ? null : province
            );
            nannies.forEach(n -> out.add(Map.of("type","nanny","item", n)));
        }

        return out;
    }
}
