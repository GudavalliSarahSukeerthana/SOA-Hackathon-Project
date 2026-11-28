
package com.klu.springmvc.controller;

import org.springframework.web.bind.annotation.*;
import com.klu.springmvc.entity.Verification;
import com.klu.springmvc.service.VerificationService;
import java.util.List;

@RestController
@RequestMapping("/verifications")
public class VerificationController {

    private final VerificationService service;

    public VerificationController(VerificationService service) {
        this.service = service;
    }

    @PostMapping
    public Verification verifyCertificate(@RequestBody Verification verification) {
        return service.verifyCertificate(verification);
    }

    @GetMapping
    public List<Verification> getAllVerifications() {
        return service.getAllVerifications();
    }

    @GetMapping("/{id}")
    public Verification getVerificationById(@PathVariable Long id) {
        return service.getVerificationById(id);
    }
}
