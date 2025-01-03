package com.propertyapp.property.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.propertyapp.property.entity.Vendor;
import com.propertyapp.property.service.VendorServic;

@RestController
@RequestMapping("/api/vendors")
public class VendorController {

    @Autowired
    private VendorServic vendorService;

    @GetMapping("/services/{serviceName}")
    public List<Vendor> getVendorsByService(@PathVariable String serviceName) {
        return vendorService.getVendorsByService(serviceName);
    }

    @GetMapping
    public List<Vendor> getAllVendors() {
        return vendorService.getAllVendors();
    }
}

