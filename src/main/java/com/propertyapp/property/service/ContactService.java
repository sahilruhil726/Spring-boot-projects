package com.propertyapp.property.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.propertyapp.property.dto.ContactInfoDto;
import com.propertyapp.property.entity.AppUser;
import com.propertyapp.property.entity.Property;
import com.propertyapp.property.entity.PropertySaleDetail;
import com.propertyapp.property.rep.AppUserRepository;
import com.propertyapp.property.rep.PropertyRepository;
import com.propertyapp.property.rep.PropertySaleDetailRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ContactService {

    @Autowired
    private PropertySaleDetailRepository propertySaleDetailRepository;

    @Autowired
    private AppUserRepository appUserRepository;
    
    @Autowired
    private PropertyRepository propertyRepository;

    public ContactInfoDto getInquiryContact(String propertyId, String contactType) {
        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new RuntimeException("Property not found"));

        if ("AGENT".equalsIgnoreCase(contactType)) {
            AppUser agent = appUserRepository.findById(property.getUserId())
                    .orElseThrow(() -> new RuntimeException("Agent not found"));
            return new ContactInfoDto("AGENT", agent.getUsername(), agent.getMobilenumber());
        } else {
            List<AppUser> admins = (List<AppUser>) appUserRepository.findByRole("ADMIN");
            if (admins.isEmpty()) {
                throw new RuntimeException("Admin not found");
            }
            AppUser admin = admins.get(0);
            return new ContactInfoDto("ADMIN", admin.getUsername(), admin.getMobilenumber());
        }
    }

}
