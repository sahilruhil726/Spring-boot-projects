package com.propertyapp.property.service;

import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.propertyapp.property.rep.AppUserRepository;

@Service
public class ReferralCodeGenerator {
    private static final String PREFIX = "Raj100";
    private static final int CODE_LENGTH = 8;
    
    @Autowired
    private AppUserRepository appuserRepository;
    
    public String generateUniqueReferralCode() {
        String code;
        do {
            code = PREFIX + RandomStringUtils.randomAlphanumeric(CODE_LENGTH).toUpperCase();
        } while (appuserRepository.existsByReferralCode(code));
        
        return code;
    }
}
