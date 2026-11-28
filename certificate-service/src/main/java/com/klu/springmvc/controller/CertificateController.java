
package com.klu.springmvc.controller;

import org.springframework.web.bind.annotation.*;
import com.klu.springmvc.entity.Certificate;
import com.klu.springmvc.service.CertificateService;
import java.util.List;

@RestController
@RequestMapping("/certificates")
public class CertificateController {

    private final CertificateService service;

    public CertificateController(CertificateService service) {
        this.service = service;
    }

    @PostMapping
    public Certificate issueCertificate(@RequestBody Certificate certificate) {
        return service.issueCertificate(certificate);
    }

    @GetMapping
    public List<Certificate> getAllCertificates() {
        return service.getAllCertificates();
    }

    @GetMapping("/{id}")
    public Certificate getCertificateById(@PathVariable Long id) {
        return service.getCertificateById(id);
    }
    
    @GetMapping("/number/{certificateNumber}")
    public Certificate getCertificateByNumber(@PathVariable String certificateNumber) {
        return service.getCertificateByNumber(certificateNumber);
    }
}
