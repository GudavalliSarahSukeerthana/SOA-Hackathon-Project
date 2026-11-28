
package com.klu.springmvc.service;

import org.springframework.stereotype.Service;
import com.klu.springmvc.entity.Certificate;
import com.klu.springmvc.repository.CertificateRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.security.MessageDigest;
import java.nio.charset.StandardCharsets;

@Service
public class CertificateService {

    private final CertificateRepository repository;

    public CertificateService(CertificateRepository repository) {
        this.repository = repository;
    }

    public Certificate issueCertificate(Certificate certificate) {
        certificate.setCertificateNumber("CERT-" + UUID.randomUUID());
        certificate.setIssueDate(LocalDate.now());
        certificate.setStatus("ISSUED");

        try {
            String data = certificate.getCertificateNumber()
                    + certificate.getStudentId()
                    + certificate.getCertificateName()
                    + certificate.getInstitutionName();

            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(data.getBytes(StandardCharsets.UTF_8));

            StringBuilder result = new StringBuilder();
            for (byte b : hash) {
                result.append(String.format("%02x", b));
            }

            certificate.setCertificateHash(result.toString());

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return repository.save(certificate);
    }

    public List<Certificate> getAllCertificates() {
        return repository.findAll();
    }

    public Certificate getCertificateById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Certificate getCertificateByNumber(String certificateNumber) {
        return repository.findByCertificateNumber(certificateNumber).orElse(null);
    }
}
