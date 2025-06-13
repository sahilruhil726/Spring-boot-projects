package com.propertyapp.property.service;

import java.math.BigDecimal;
import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.propertyapp.property.entity.AppUser;
import com.propertyapp.property.entity.PropertySaleDetail;
import com.propertyapp.property.entity.Referral;
import com.propertyapp.property.rep.AppUserRepository;
import com.propertyapp.property.rep.PropertySaleDetailRepository;
import com.propertyapp.property.rep.ReferralRepository;

@Service
public class ReferralServiceImpl {
    
    @Autowired
    private AppUserRepository userRepository;
    
    
    @Autowired
    private ReferralRepository referralRepository;
    
 
    

    // Add to registration
    public void processReferralOnRegistration(String referralCode, AppUser newUser) {
        if (referralCode != null && !referralCode.isEmpty()) {
            AppUser referrer = userRepository.findByReferralCode(referralCode)
                .orElseThrow(() -> new IllegalArgumentException("Invalid referral code"));
            
            newUser.setReferredBy(referrer.getUsername());
            userRepository.save(newUser);
        }
    }

        
    public void handleReferralAfterSale(String buyerId, PropertySaleDetail saleDetail) {
        AppUser buyer = userRepository.findById(buyerId)
                .orElseThrow(() -> new RuntimeException("Buyer not found"));

        // Step 1: Check if this buyer was referred by someone → mark referral as used
        List<Referral> referrals = referralRepository.findByReferee(buyer);
        if (!referrals.isEmpty()) {
            Referral referral = referrals.get(0); // You can decide how to handle multiple
            if (!referral.isUsed()) {
                referral.setUsed(true); // Mark that the referee has now made a purchase
                referralRepository.save(referral);
            }
        }

        // Step 2: Check if this buyer is a referrer with any successful referrals
        List<Referral> successfulReferrals = referralRepository.findByReferrerAndUsedTrue(buyer);
        if (!successfulReferrals.isEmpty()) {
            // Apply 20% discount to this buyer's purchase
            BigDecimal discount = saleDetail.getSalePrice().multiply(new BigDecimal("0.20"));
            saleDetail.setReferralDiscountAmount(discount);
            saleDetail.setFinalPriceAfterDiscount(saleDetail.getSalePrice().subtract(discount));
            saleDetail.setReferralApplied(true);
            saleDetail.setReferredBy(null); // Buyer is not referred by anyone now
        }
    }


   

   
//        public void applyReferrerDiscountIfEligible(PropertySaleDetail saleDetail) {
//            AppUser buyer = userRepository.findById(saleDetail.getUserId())
//                    .orElseThrow(() -> new RuntimeException("Buyer not found"));
//
//            // Check if this buyer is a referrer
//            List<Referral> successfulReferrals = referralRepository.findByReferrerAndUsedTrue(buyer);
//
//            if (!successfulReferrals.isEmpty()) {
//                // Apply 20% discount on sale price
//                BigDecimal discount = saleDetail.getSalePrice().multiply(new BigDecimal("0.20"));
//                saleDetail.setReferralDiscountAmount(discount);
//                saleDetail.setFinalPriceAfterDiscount(saleDetail.getSalePrice().subtract(discount));
//                saleDetail.setReferralApplied(true);
//                saleDetail.setReferredBy(null); // Optional: no one referred the referrer
//            }
//        }
    }

