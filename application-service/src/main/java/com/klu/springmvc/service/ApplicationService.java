
package com.klu.springmvc.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.klu.springmvc.entity.Application;
import com.klu.springmvc.repository.ApplicationRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class ApplicationService {

    private final ApplicationRepository repository;
    private final RestClient restClient = RestClient.create("http://localhost:8003");

    public ApplicationService(ApplicationRepository repository) {
        this.repository = repository;
    }

    public Application submitApplication(Application application) {
        application.setStatus("PENDING");
        application.setAppliedAt(LocalDateTime.now());
        return repository.save(application);
    }

    public Application approveApplication(Long id) {
        Application application = repository.findById(id).orElse(null);

        if (application == null) {
            return null;
        }

        application.setStatus("APPROVED");
        application = repository.save(application);

        Map<String, Object> certificate = Map.of(
            "applicationId", application.getId(),
            "studentId", application.getStudentId(),
            "certificateName", application.getCertificateName(),
            "institutionName", application.getInstitutionName()
        );

        restClient.post()
                .uri("/certificates")
                .body(certificate)
                .retrieve()
                .body(Map.class);

        return application;
    }

    public List<Application> getAllApplications() {
        return repository.findAll();
    }

    public Application getApplicationById(Long id) {
        return repository.findById(id).orElse(null);
    }
}
