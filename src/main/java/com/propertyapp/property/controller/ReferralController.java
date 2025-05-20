package com.propertyapp.property.controller;

import java.util.Collections;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.propertyapp.property.entity.AppUser;
import com.propertyapp.property.service.ReferralService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
@RequestMapping("/api/referrals")
public class ReferralController {
    @Autowired
    private ReferralService referralService;
    
    @GetMapping("/generate/{userId}")
    public ResponseEntity<Map<String, String>> generateReferralLink(
            @PathVariable String userId) {
        String referralLink = referralService.createReferralLink(userId);
        return ResponseEntity.ok(Collections.singletonMap("referralLink", referralLink));
    }
    
    @GetMapping("/validate")
    public ResponseEntity<Map<String, Boolean>> validateReferralCode(
            @RequestParam String code) {
        boolean isValid = referralService.validateReferralLink(code);
        return ResponseEntity.ok(Collections.singletonMap("isValid", isValid));
    }
    
    @PostMapping("/apply")
    public ResponseEntity<Map<String, String>> applyReferral(
            @RequestParam String referralCode,
            @RequestBody AppUser newUser) {
        referralService.processReferral(referralCode, newUser);
        return ResponseEntity.ok(Collections.singletonMap("message", "Referral applied successfully"));
    }
}
