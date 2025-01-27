package com.propertyapp.property.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.propertyapp.property.entity.Vendor;
import com.propertyapp.property.rep.VendorRepository;

import java.util.List;
import java.util.Optional;

@Service
public class VendorServic {

    @Autowired
    private VendorRepository vendorRepository;
    
 // Add a new vendor
    public Vendor addVendor(Vendor vendor) {
        return vendorRepository.save(vendor);
    }
    // Update an existing vendor
    public Vendor updateVendor(String id, Vendor updatedVendor) {
        Optional<Vendor> existingVendor = vendorRepository.findById(id);
        if (existingVendor.isPresent()) {
            Vendor vendor = existingVendor.get();
            vendor.setName(updatedVendor.getName());
            vendor.setContactInfo(updatedVendor.getContactInfo());
            vendor.setServices(updatedVendor.getServices());
            vendor.setRatings(updatedVendor.getRatings());
            vendor.setAvailability(updatedVendor.getAvailability());
            return vendorRepository.save(vendor);
        }
        return null; // Vendor not found
    }
      // Delete a vendor
    public void deleteVendor(String id) {
        vendorRepository.deleteById(id);
    }
    // Get vendors by availability
    public List<Vendor> getVendorsByAvailability(String availability) {
        return vendorRepository.findByAvailability(availability);
    }

    public List<Vendor> getVendorsByService(String serviceName) {
        return vendorRepository.findByServicesContaining(serviceName);
    }

    public List<Vendor> getAllVendors() {
        return vendorRepository.findAll();
    }
}

