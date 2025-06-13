package com.propertyapp.property.service;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.propertyapp.property.entity.AppUser;
import com.propertyapp.property.entity.Referral;
import com.propertyapp.property.rep.AppUserRepository;
import com.propertyapp.property.rep.ReferralRepository;

@Service
public class ReferralService {
    @Autowired
    private AppUserRepository userRepository;
    
    @Autowired
    private ReferralRepository referralRepository;
    
    @Autowired
    private ReferralCodeGenerator codeGenerator;
    
    public String createReferralLink(String userId) {
        AppUser user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        if (user.getReferralCode() == null) {
            user.setReferralCode(codeGenerator.generateUniqueReferralCode());
            userRepository.save(user);
        }
        
        return "https://yourapp.com/signup?ref=" + user.getReferralCode();
    }
    
    public boolean validateReferralLink(String referralCode) {
        if (!referralCode.startsWith("Raj100")) {
            return false;
        }
        return userRepository.existsByReferralCode(referralCode);
    }
    
    @Transactional
    public void processReferral(String referralCode, AppUser newUser) {
        AppUser referrer = userRepository.findByReferralCode(referralCode)
                .orElseThrow(() -> new RuntimeException("Invalid referral code"));
        
        // Prevent self-referral
        if (referrer.getId().equals(newUser.getId())) {
            throw new RuntimeException("Cannot refer yourself");
        }
        if (referrer.getId() == null) {
            throw new IllegalStateException("Referrer user has a NULL ID.  This should not happen, check your data.");
        }
        Referral referral = new Referral();
        referral.setReferrer(referrer);
        referral.setReferee(newUser);
        referral.setReferralDate(new Date());
        referral.setUsed(false);
        
        referralRepository.save(referral);
        
        // Update user references
        newUser.setReferredBy(referrer.getUsername());
        userRepository.save(newUser);
    }
}
