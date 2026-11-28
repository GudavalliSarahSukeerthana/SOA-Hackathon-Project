
package com.klu.springmvc.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.klu.springmvc.entity.Institution;
import com.klu.springmvc.repository.InstitutionRepository;

@Service
public class InstitutionService {

    private final InstitutionRepository repository;

    public InstitutionService(InstitutionRepository repository) {
        this.repository = repository;
    }

    public Institution addInstitution(Institution institution) {
        return repository.save(institution);
    }

    public List<Institution> getAllInstitutions() {
        return repository.findAll();
    }

    public Institution getInstitutionById(Long id) {
        return repository.findById(id).orElse(null);
    }
}
