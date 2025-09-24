package com.example.demo.controller;

import com.example.demo.entity.SubscriptionType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/subscription")
@CrossOrigin(origins = "*")
public class SubscriptionController {
    
    @GetMapping("/plans")
    public ResponseEntity<Map<String, Object>> getSubscriptionPlans() {
        Map<String, Object> response = new HashMap<>();
        
        // Basic Plan
        Map<String, Object> basicPlan = new HashMap<>();
        basicPlan.put("name", SubscriptionType.BASIC.getName());
        basicPlan.put("price", SubscriptionType.BASIC.getPrice());
        basicPlan.put("maxDevices", SubscriptionType.BASIC.getMaxDevices());
        basicPlan.put("quality", SubscriptionType.BASIC.getQuality());
        basicPlan.put("contentAccess", SubscriptionType.BASIC.getContentAccess());
        basicPlan.put("features", new String[]{
            "HD Quality Streaming",
            "Access to Basic Content",
            "Watch on 1 Device",
            "Mobile & Tablet Access",
            "Basic Support"
        });
        
        // Standard Plan
        Map<String, Object> standardPlan = new HashMap<>();
        standardPlan.put("name", SubscriptionType.STANDARD.getName());
        standardPlan.put("price", SubscriptionType.STANDARD.getPrice());
        standardPlan.put("maxDevices", SubscriptionType.STANDARD.getMaxDevices());
        standardPlan.put("quality", SubscriptionType.STANDARD.getQuality());
        standardPlan.put("contentAccess", SubscriptionType.STANDARD.getContentAccess());
        standardPlan.put("features", new String[]{
            "Full HD Quality Streaming",
            "Access to All Content",
            "Watch on 2 Devices",
            "All Device Access",
            "Download for Offline",
            "Priority Support"
        });
        
        // Premium Plan
        Map<String, Object> premiumPlan = new HashMap<>();
        premiumPlan.put("name", SubscriptionType.PREMIUM.getName());
        premiumPlan.put("price", SubscriptionType.PREMIUM.getPrice());
        premiumPlan.put("maxDevices", SubscriptionType.PREMIUM.getMaxDevices());
        premiumPlan.put("quality", SubscriptionType.PREMIUM.getQuality());
        premiumPlan.put("contentAccess", SubscriptionType.PREMIUM.getContentAccess());
        premiumPlan.put("features", new String[]{
            "4K Ultra HD Quality",
            "Access to Premium Content",
            "Watch on 4 Devices",
            "All Device Access",
            "Unlimited Downloads",
            "Early Access to New Releases",
            "24/7 Premium Support",
            "Exclusive Content"
        });
        
        Map<String, Object> plans = new HashMap<>();
        plans.put("basic", basicPlan);
        plans.put("standard", standardPlan);
        plans.put("premium", premiumPlan);
        
        response.put("success", true);
        response.put("plans", plans);
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/features-comparison")
    public ResponseEntity<Map<String, Object>> getFeaturesComparison() {
        Map<String, Object> response = new HashMap<>();
        
        Map<String, Object> comparison = new HashMap<>();
        comparison.put("videoQuality", Map.of(
            "basic", "HD (720p)",
            "standard", "Full HD (1080p)",
            "premium", "4K Ultra HD"
        ));
        comparison.put("simultaneousStreams", Map.of(
            "basic", 1,
            "standard", 2,
            "premium", 4
        ));
        comparison.put("downloadLimit", Map.of(
            "basic", "No Downloads",
            "standard", "5 Downloads",
            "premium", "Unlimited"
        ));
        comparison.put("deviceSupport", Map.of(
            "basic", "Mobile & Tablet",
            "standard", "All Devices",
            "premium", "All Devices"
        ));
        comparison.put("contentAccess", Map.of(
            "basic", "Basic Library",
            "standard", "Full Library",
            "premium", "Premium + Exclusive"
        ));
        comparison.put("support", Map.of(
            "basic", "Basic",
            "standard", "Priority",
            "premium", "24/7 Premium"
        ));
        
        response.put("success", true);
        response.put("comparison", comparison);
        
        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/calculate-price")
    public ResponseEntity<Map<String, Object>> calculatePrice(@RequestBody Map<String, Object> requestData) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            String planType = requestData.get("planType").toString();
            boolean isYearly = Boolean.parseBoolean(requestData.get("isYearly").toString());
            
            SubscriptionType subscriptionType = SubscriptionType.valueOf(planType.toUpperCase());
            double monthlyPrice = subscriptionType.getPrice();
            double yearlyPrice = monthlyPrice * 12;
            
            if (isYearly) {
                // Apply 20% discount for yearly subscription
                yearlyPrice = yearlyPrice * 0.8;
            }
            
            Map<String, Object> pricing = new HashMap<>();
            pricing.put("monthlyPrice", monthlyPrice);
            pricing.put("yearlyPrice", yearlyPrice);
            pricing.put("yearlyDiscount", isYearly ? 0.2 : 0.0);
            pricing.put("savings", isYearly ? monthlyPrice * 12 * 0.2 : 0.0);
            
            response.put("success", true);
            response.put("pricing", pricing);
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
}







