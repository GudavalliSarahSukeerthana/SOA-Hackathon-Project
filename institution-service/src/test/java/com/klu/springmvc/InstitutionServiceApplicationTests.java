
package com.klu.springmvc;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import com.klu.springmvc.entity.Institution;
import com.klu.springmvc.repository.InstitutionRepository;
import com.klu.springmvc.service.InstitutionService;

import org.mockito.Mockito;

class InstitutionServiceApplicationTests {

    @Test
    void testInstitutionRegistration() {

        InstitutionRepository repository =
                Mockito.mock(InstitutionRepository.class);

        Institution institution = new Institution();
        institution.setInstitutionName("KL University");
        institution.setInstitutionCode("KLU");
        institution.setEmail("klu@test.com");
        institution.setAddress("Vaddeswaram");

        Mockito.when(repository.save(Mockito.any(Institution.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        InstitutionService service = new InstitutionService(repository);

        Institution result = service.addInstitution(institution);

        assertEquals("KL University", result.getInstitutionName());
        assertEquals("KLU", result.getInstitutionCode());
        assertEquals("klu@test.com", result.getEmail());
        assertEquals("Vaddeswaram", result.getAddress());
    }
}
