
package com.klu.springmvc.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.core.Authentication;

@RestController
public class TestController {

    @GetMapping("/api/test")
    public String test(Authentication authentication) {
        return "Authenticated successfully: " + authentication.getName();
    }
}
