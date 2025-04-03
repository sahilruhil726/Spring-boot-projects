package com.propertyapp.property.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.propertyapp.property.entity.VendorService;
import com.propertyapp.property.rep.ServiceRepository;

import com.propertyapp.property.service.ServiceManager;


import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api/services")
public class ServiceController {

    @Autowired
    private ServiceManager serviceListingService;
    
    @Autowired
    private ServiceRepository servicerepository;

    @PostMapping("/add")
    public ResponseEntity<VendorService> addService(@Valid @RequestBody VendorService service) {
        VendorService createdService = serviceListingService.addService(service);
        return ResponseEntity.ok(createdService);
    }

    @PutMapping("/{id}/edit")
    public ResponseEntity<VendorService> editService(@PathVariable String id,@Valid @RequestBody VendorService service) {
        VendorService updatedService = serviceListingService.editService(id, service);
        return ResponseEntity.ok(updatedService);
    }

    @GetMapping("/agent/{agentId}")
    public ResponseEntity<List<VendorService>> getAgentServices(@PathVariable String agentId) {
        List<VendorService> services = serviceListingService.getServicesByAgentId(agentId);
        return ResponseEntity.ok(services);
    }
    @DeleteMapping("/vendor/{id}")
    public ResponseEntity<?> deleteVendor(@PathVariable String id) {
        if (!servicerepository.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Vendor not found");
        }

        servicerepository.deleteById(id);; // Calling the service method to delete the vendor
        return ResponseEntity.ok("Vendor deleted successfully");
    }
}

