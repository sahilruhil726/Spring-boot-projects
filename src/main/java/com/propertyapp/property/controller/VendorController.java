package com.propertyapp.property.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.propertyapp.property.entity.Vendor;
import com.propertyapp.property.service.VendorServic;

@RestController
@RequestMapping("/api/vendors")
public class VendorController {

    @Autowired
    private VendorServic vendorService;
    
 // Add a new vendor
    @PostMapping
    public ResponseEntity<Vendor> addVendor(@RequestBody Vendor vendor) {
        return ResponseEntity.ok(vendorService.addVendor(vendor));
    }
    
 // Update an existing vendor
    @PutMapping("/{id}")
    public ResponseEntity<Vendor> updateVendor(@PathVariable String id, @RequestBody Vendor updatedVendor) {
        Vendor vendor = vendorService.updateVendor(id, updatedVendor);
        if (vendor == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(vendor);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteVendor(@PathVariable String id) {
        vendorService.deleteVendor(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/services/{serviceName}")
    public List<Vendor> getVendorsByService(@PathVariable String serviceName) {
        return vendorService.getVendorsByService(serviceName);
    }

    @GetMapping
    public List<Vendor> getAllVendors() {
        return vendorService.getAllVendors();
    }
    // Search vendors by availability
    @GetMapping("/availability/{status}")
    public ResponseEntity<List<Vendor>> getVendorsByAvailability(@PathVariable String status) {
        return ResponseEntity.ok(vendorService.getVendorsByAvailability(status));
    }
}

