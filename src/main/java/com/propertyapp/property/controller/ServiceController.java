package com.propertyapp.property.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.propertyapp.property.entity.AppUser;
import com.propertyapp.property.entity.Service;
import com.propertyapp.property.entity.ServiceDTO;
import com.propertyapp.property.rep.AppUserRepository;
import com.propertyapp.property.rep.ServiceRepository;
import com.propertyapp.property.response.ApiResponse;
import com.propertyapp.property.service.ServiceService;

import io.swagger.v3.oas.annotations.Operation;

import java.security.Principal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/services") // Base URL for all service APIs
@CrossOrigin(origins = "http://localhost:3000") // Allow frontend requests
public class ServiceController {

    @Autowired
    private ServiceService serviceService;
    
    @Autowired
    private AppUserRepository appUserRepository;
    
    @Autowired
    private ServiceRepository serviceRepository;

    // ✅ 1. Add a new service
    @PostMapping
    public ResponseEntity<?> addService(@RequestBody ServiceDTO serviceDTO, Principal principal) {
        String username = principal.getName();
        Optional<AppUser> userOpt = appUserRepository.findByUsername(username);

        if (userOpt.isEmpty()) {
            return ResponseEntity.status(401).body(new ApiResponse<>(
                    401,
                    "Unauthorized: Invalid user.",
                    LocalDateTime.now(),
                    "User not found",
                    null
            ));
        }

        AppUser user = userOpt.get();

        Service service = new Service();
        service.setServiceType(serviceDTO.getServiceType());
        service.setAgentFirmName(serviceDTO.getAgentFirmName());
        service.setAmount(serviceDTO.getAmount());
        service.setMobileNumber(serviceDTO.getMobileNumber());
        service.setUserId(user.getId());

        Service savedService = serviceService.addService(service);

        return ResponseEntity.ok(service);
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
    @DeleteMapping("/{serviceId}")
    @Operation(summary = "Delete a service", description = "Deletes a service by its ID")
    public ResponseEntity<ApiResponse<String>> deleteService(@PathVariable String serviceId) {
        boolean deleted = serviceService.deleteServiceById(serviceId);

        if (!deleted) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(404, "Service not found", LocalDateTime.now(), null, null));
        }

        return ResponseEntity.ok(
                new ApiResponse<>(200, "Service deleted successfully", LocalDateTime.now(), null, "Service with ID " + serviceId + " was deleted.")
        );
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "Get services by user ID", description = "Returns all services uploaded by a specific user")
    public ResponseEntity<?> getServicesByUserId(@PathVariable String userId) {
        List<Service> services = serviceService.getServicesByUserId(userId);

        if (services.isEmpty()) {
            // Send error manually — won't be wrapped by GlobalResponseAdvice
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(
                            HttpStatus.NOT_FOUND.value(),
                            "No services found for userId: " + userId,
                            LocalDateTime.now(),
                            "User ID not found or has no services",
                            null
                    ));
        }

        // ✅ Will be wrapped by GlobalResponseAdvice
        return ResponseEntity.ok(services);
    }



}

