package com.propertyapp.property.controller;

import com.propertyapp.property.entity.Referral;
import com.propertyapp.property.rep.AppUserRepository;
import com.propertyapp.property.service.ReferralService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/referrals")
public class ReferralController {

    @Autowired
    private ReferralService referralService;
    
    @Autowired
    private AppUserRepository appUserRepository;

    /**
     * Endpoint to create a referral link.
     *
     * @param referrerId ID of the user/agent creating the referral link.
     * @return Response with the generated referral link.
     */
    @PostMapping("/create")
    public ResponseEntity<?> createReferral(@RequestParam String referrerId) {
        // Check if the user with the referrerId exists in the database by username
        if (!appUserRepository.findByUsername(referrerId).isPresent()) {
            return ResponseEntity.badRequest().body("Invalid referrer ID.");
        }
        String referralLink = referralService.generateReferralLink(referrerId);
        Referral referral = referralService.createReferral(referrerId, referralLink, 0.0);

        // Return the referral object with the generated link
        return ResponseEntity.ok(referral);
    }

    /**
     * Endpoint to fetch all referrals by referrer ID.
     *
     * @param referrerId ID of the user/agent whose referrals are being fetched.
     * @return List of referrals for the given referrer.
     */
    @GetMapping("/{referrerId}")
    public ResponseEntity<List<Referral>> getReferralsByReferrer(@PathVariable String referrerId) {
        List<Referral> referrals = referralService.getReferralsByReferrer(referrerId);
        return ResponseEntity.ok(referrals);
    }

    /**
     * Endpoint to fetch total commission for a referrer.
     *
     * @param referrerId ID of the user/agent whose commission is being fetched.
     * @return Total commission amount for the referrer.
     */
    @GetMapping("/commissions/{referrerId}")
    public ResponseEntity<?> getTotalCommission(@PathVariable String referrerId) {
        double totalCommission = referralService.getTotalCommission(referrerId);
        return ResponseEntity.ok(
                String.format("Total commission for referrer %s: %.2f", referrerId, totalCommission)
        );
    }
}

