package com.propertyapp.property.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.propertyapp.property.entity.Vendor;
import com.propertyapp.property.rep.VendorRepository;

import java.util.List;

@Service
public class VendorServic {

    @Autowired
    private VendorRepository vendorRepository;

    public List<Vendor> getVendorsByService(String serviceName) {
        return vendorRepository.findByServicesContaining(serviceName);
    }

    public List<Vendor> getAllVendors() {
        return vendorRepository.findAll();
    }
}

