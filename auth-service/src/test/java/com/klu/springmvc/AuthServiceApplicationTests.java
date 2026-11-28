
package com.klu.springmvc;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import com.klu.springmvc.entity.User;
import com.klu.springmvc.repository.UserRepository;
import com.klu.springmvc.service.AuthService;
import com.klu.springmvc.dto.RegisterRequest;
import com.klu.springmvc.security.JwtService;

import org.mockito.Mockito;
import org.springframework.security.crypto.password.PasswordEncoder;

class AuthServiceApplicationTests {

    @Test
    void testUserRegistration() {

        UserRepository repository = Mockito.mock(UserRepository.class);
        PasswordEncoder encoder = Mockito.mock(PasswordEncoder.class);
        JwtService jwtService = Mockito.mock(JwtService.class);

        RegisterRequest request = new RegisterRequest();
        request.setName("Sarah");
        request.setEmail("sarah@test.com");
        request.setPassword("password123");

        Mockito.when(repository.existsByEmail("sarah@test.com"))
                .thenReturn(false);

        Mockito.when(encoder.encode("password123"))
                .thenReturn("encryptedPassword");

        Mockito.when(repository.save(Mockito.any(User.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        AuthService service = new AuthService(repository, encoder, jwtService);

        User result = service.register(request);

        assertEquals("sarah@test.com", result.getEmail());
        assertEquals("encryptedPassword", result.getPassword());
        assertEquals("USER", result.getRole());
    }
}
