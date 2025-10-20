package com.example.vehicleservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")  // Root URL
    public String home() {
        return "Welcome to Vehicle Service API! Use /api/vehicles endpoints.";
    }

    @GetMapping("/health")  // Optional: health check
    public String health() {
        return "API is running!";
    }
}
