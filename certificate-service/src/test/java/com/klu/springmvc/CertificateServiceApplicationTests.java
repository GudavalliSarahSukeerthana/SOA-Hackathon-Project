
package com.klu.springmvc;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import com.klu.springmvc.entity.Certificate;
import com.klu.springmvc.repository.CertificateRepository;
import com.klu.springmvc.service.CertificateService;

import java.util.Optional;

import org.mockito.Mockito;

class CertificateServiceApplicationTests {

    @Test
    void testIssueCertificate() {

        CertificateRepository repository = Mockito.mock(CertificateRepository.class);

        Certificate certificate = new Certificate();
        certificate.setStudentId(101L);
        certificate.setCertificateName("BTech Certificate");
        certificate.setInstitutionName("KL University");

        Mockito.when(repository.save(Mockito.any(Certificate.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        CertificateService service = new CertificateService(repository);

        Certificate result = service.issueCertificate(certificate);

        assertEquals("ISSUED", result.getStatus());
        assertNotNull(result.getCertificateNumber());
        assertNotNull(result.getIssueDate());
        assertNotNull(result.getCertificateHash());
        assertEquals(64, result.getCertificateHash().length());
    }
}
