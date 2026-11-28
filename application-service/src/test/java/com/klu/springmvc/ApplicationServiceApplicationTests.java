
package com.klu.springmvc;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import com.klu.springmvc.entity.Application;
import com.klu.springmvc.repository.ApplicationRepository;
import com.klu.springmvc.service.ApplicationService;

import org.mockito.Mockito;

class ApplicationServiceApplicationTests {

    @Test
    void testSubmitApplication() {

        ApplicationRepository repository = Mockito.mock(ApplicationRepository.class);

        Application application = new Application();
        application.setStudentId(101L);
        application.setCertificateName("BTech Certificate");
        application.setInstitutionName("KL University");

        Mockito.when(repository.save(Mockito.any(Application.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        ApplicationService service = new ApplicationService(repository);

        Application result = service.submitApplication(application);

        assertEquals("PENDING", result.getStatus());
        assertNotNull(result.getAppliedAt());
    }
}
