package com.example.employee_management.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller providing a test endpoint for AIDLC verification.
 */
@RestController
@RequestMapping("/api/test")
public class TestController {

    /**
     * Returns a static greeting string for local and integration testing.
     *
     * @return {@code "Hello from AIDLC"}
     */
    @GetMapping
    public String testGreeting() {
        return "Hello from AIDLC";
    }
}
