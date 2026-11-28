
package com.klu.springmvc.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.klu.springmvc.entity.Institution;
import com.klu.springmvc.service.InstitutionService;

@RestController
@RequestMapping("/institutions")
public class InstitutionController {

    private final InstitutionService service;

    public InstitutionController(InstitutionService service) {
        this.service = service;
    }

    @PostMapping
    public Institution addInstitution(@RequestBody Institution institution) {
        return service.addInstitution(institution);
    }

    @GetMapping
    public List<Institution> getAllInstitutions() {
        return service.getAllInstitutions();
    }

    @GetMapping("/{id}")
    public Institution getInstitutionById(@PathVariable Long id) {
        return service.getInstitutionById(id);
    }
}
