package com.example.Custmore.controller;

import com.example.Custmore.entity.Customer;
import com.example.Custmore.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private CustomerService customerService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credentials) {
        String name = credentials.get("name");
        String email = credentials.get("email");

        if (name == null || email == null) {
            return ResponseEntity.badRequest().body("Name and email are required.");
        }

        Optional<Customer> customer = customerService.login(name, email);

        if (customer.isPresent()) {
            // In a real application, you would generate a JWT token or create a session here
            return ResponseEntity.ok(Map.of("message", "Login successful", "customer", customer.get()));
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid name or email.");
        }
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout() {
        return ResponseEntity.ok(Map.of("message", "Logout successful"));
    }
}
