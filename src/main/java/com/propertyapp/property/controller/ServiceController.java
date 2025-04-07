package com.propertyapp.property.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.propertyapp.property.entity.Service;
import com.propertyapp.property.service.ServiceService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/services") // Base URL for all service APIs
@CrossOrigin(origins = "http://localhost:3000") // Allow frontend requests
public class ServiceController {

    @Autowired
    private ServiceService serviceService;

    // ✅ 1. Add a new service
    @PostMapping
    public ResponseEntity<Service> addService(@RequestBody Service service) {
        return ResponseEntity.ok(serviceService.addService(service));
    }

    // ✅ 2. Get all services
    @GetMapping
    public ResponseEntity<List<Service>> getAllServices() {
        return ResponseEntity.ok(serviceService.getAllServices());
    }

    // ✅ 3. Get service by ID
    @GetMapping("/{id}")
    public ResponseEntity<Service> getServiceById(@PathVariable String id) {
        Optional<Service> service = serviceService.getServiceById(id);
        return service.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // ✅ 4. Update service
    @PutMapping("/{id}")
    public ResponseEntity<Service> updateService(@PathVariable String id, @RequestBody Service service) {
        return ResponseEntity.ok(serviceService.updateService(id, service));
    }

    // ✅ 5. Delete service
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteService(@PathVariable String id) {
        serviceService.deleteService(id);
        return ResponseEntity.ok("Service deleted successfully");
    }
}

