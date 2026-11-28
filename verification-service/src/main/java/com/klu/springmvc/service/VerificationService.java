
package com.klu.springmvc.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

import com.klu.springmvc.entity.Verification;
import com.klu.springmvc.repository.VerificationRepository;

@Service
public class VerificationService {

    private final VerificationRepository repository;
    private final RestClient restClient;

    public VerificationService(VerificationRepository repository, RestClient.Builder builder) {
        this.repository = repository;
        this.restClient = builder.baseUrl("http://localhost:8003").build();
    }

    public Verification verifyCertificate(Verification verification) {
        try {
            Map<?, ?> certificate = restClient.get()
                    .uri("/certificates/number/{certificateNumber}",
                            verification.getCertificateNumber())
                    .retrieve()
                    .body(Map.class);

            if (certificate != null
                    && verification.getStudentId().equals(
                            Long.valueOf(certificate.get("studentId").toString()))
                    && "ISSUED".equals(certificate.get("status"))) {
                verification.setVerificationStatus("VERIFIED");
            } else {
                verification.setVerificationStatus("REJECTED");
            }

        } catch (HttpClientErrorException.NotFound e) {
            verification.setVerificationStatus("REJECTED");
        }

        verification.setVerifiedAt(LocalDateTime.now());
        return repository.save(verification);
    }

    public List<Verification> getAllVerifications() {
        return repository.findAll();
    }

    public Verification getVerificationById(Long id) {
        return repository.findById(id).orElse(null);
    }
}
