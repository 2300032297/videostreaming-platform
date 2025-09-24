package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class SimpleController {
    
    @GetMapping("/test")
    public String test() {
        return "Spring Boot is working!";
    }
    
    @GetMapping("/status")
    public Map<String, String> status() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "StreamingHub API is running!");
        response.put("status", "active");
        response.put("version", "1.0.0");
        return response;
    }
}











