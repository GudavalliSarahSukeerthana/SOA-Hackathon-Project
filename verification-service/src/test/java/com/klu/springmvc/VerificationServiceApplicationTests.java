package com.klu.springmvc;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import com.klu.springmvc.entity.Verification;
import com.klu.springmvc.repository.VerificationRepository;
import com.klu.springmvc.service.VerificationService;

import org.mockito.Mockito;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestClient;

class VerificationServiceApplicationTests {

    @Test
    void testVerifyCertificate() {

        VerificationRepository repository = Mockito.mock(VerificationRepository.class);

        RestClient.Builder builder = RestClient.builder();
        MockRestServiceServer server =
                MockRestServiceServer.bindTo(builder).build();

        server.expect(request ->
                assertEquals(
                    "http://localhost:8003/certificates/number/CERT-TEST",
                    request.getURI().toString()
                ))
                .andRespond(org.springframework.test.web.client.response.MockRestResponseCreators
                        .withSuccess(
                            "{\"studentId\":101,\"status\":\"ISSUED\"}",
                            MediaType.APPLICATION_JSON
                        ));

        VerificationService service = new VerificationService(repository, builder);

        Verification verification = new Verification();
        verification.setCertificateNumber("CERT-TEST");
        verification.setStudentId(101L);

        Mockito.when(repository.save(Mockito.any(Verification.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Verification result = service.verifyCertificate(verification);

        assertEquals("VERIFIED", result.getVerificationStatus());
        assertNotNull(result.getVerifiedAt());

        server.verify();
    }
}