package com.propertyapp.property.service;

import com.propertyapp.property.entity.Referral;
import com.propertyapp.property.rep.ReferralRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
public class ReferralService {

    @Autowired
    private ReferralRepository referralRepository;

    public Referral createReferral(String referrerId, String referralLink, double commissionAmount) {
        Referral referral = new Referral();
        referral.setReferrerId(referrerId);
        referral.setReferralLink(referralLink);
        referral.setCommissionAmount(commissionAmount);
        referral.setSuccessful(false);
        referral.setCreatedAt(new Date());
        return referralRepository.save(referral);
    }

    public void markReferralAsSuccessful(String referralLink, String refereeId) {
        Referral referral = referralRepository.findByReferralLink(referralLink);
        if (referral != null) {
            referral.setSuccessful(true);
            referral.setRefereeId(refereeId);
            referralRepository.save(referral);
        }
    }
    public String generateReferralLink(String referrerId) {
        // Generate a unique referral code
        String uniqueCode = UUID.randomUUID().toString();

        // Get the base URL dynamically
        String baseUrl = ServletUriComponentsBuilder.fromCurrentContextPath().build().toUriString();

        // Construct the full referral link
        return baseUrl + "/referral/" + uniqueCode;
    }

    public List<Referral> getReferralsByReferrer(String referrerId) {
        return referralRepository.findByReferrerId(referrerId);
    }
    public double getTotalCommission(String referrerId) {
        List<Referral> referrals = referralRepository.findByReferrerId(referrerId);
        return referrals.stream()
                .filter(Referral::isSuccessful)
                .mapToDouble(Referral::getCommissionAmount)
                .sum();
    }
}

