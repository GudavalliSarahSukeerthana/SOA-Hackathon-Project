
package com.klu.springmvc.controller;

import org.springframework.web.bind.annotation.*;
import com.klu.springmvc.entity.Application;
import com.klu.springmvc.service.ApplicationService;
import java.util.List;

@RestController
@RequestMapping("/applications")
public class ApplicationController {

    private final ApplicationService service;

    public ApplicationController(ApplicationService service) {
        this.service = service;
    }

    @PostMapping
    public Application submitApplication(@RequestBody Application application) {
        return service.submitApplication(application);
    }

    @GetMapping
    public List<Application> getAllApplications() {
        return service.getAllApplications();
    }

    @GetMapping("/{id}")
    public Application getApplicationById(@PathVariable Long id) {
        return service.getApplicationById(id);
    }
    
    @PutMapping("/{id}/approve")
    public Application approveApplication(@PathVariable Long id) {
        return service.approveApplication(id);
    }
}
