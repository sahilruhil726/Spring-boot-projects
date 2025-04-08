package com.propertyapp.property.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import com.propertyapp.property.entity.AppUser;
import com.propertyapp.property.entity.Property;
import com.propertyapp.property.entity.PropertyUploadRequest;
import com.propertyapp.property.rep.AppUserRepository;
import com.propertyapp.property.service.PropertyService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/properties")
@Tag(name = "Property Controller", description = "APIs for managing properties")
public class PropertyController {

    @Autowired
    private PropertyService propertyService;
    
    @Autowired
    private AppUserRepository appUserRepository;

    @GetMapping("/search")
    @Operation(summary = "Search properties", description = "Search properties by city, area, or sector")
    public List<Property> searchProperties(
            @RequestParam String city,
            @RequestParam(required = false) String area,
            @RequestParam(required = false) String sector) {
        return propertyService.searchProperties(city, area, sector);
    }

    @PostMapping("/upload")
    @Operation(summary = "Add property", description = "Add a new property to the system")
    public ResponseEntity<String> uploadProperty(@Valid @RequestBody PropertyUploadRequest propertyUploadRequest) {
    	String username = SecurityContextHolder.getContext().getAuthentication().getName();
    	// Get user ID from DB using username
        Optional<AppUser> userOpt = appUserRepository.findByUsername(username);
        if (userOpt.isEmpty()) {
            return ResponseEntity.status(404).body("User not found");
        }

        String userId = userOpt.get().getId();
        propertyService.uploadProperty(propertyUploadRequest,userId);
        return ResponseEntity.ok("Property saved successfully");
    }
    
    @GetMapping("/{propertyId}")
    public ResponseEntity<Property> getPropertyDetails(@PathVariable String propertyId) {
        Property property = propertyService.getPropertyById(propertyId);
        return ResponseEntity.ok(property);
    }
    @GetMapping("/user/{userId}")
    @Operation(summary = "Get properties by user ID", description = "Returns all properties uploaded by a specific user")
    public ResponseEntity<List<Property>> getPropertiesByUserId(@PathVariable String userId) {
        List<Property> properties = propertyService.getPropertiesByUserId(userId);
        return ResponseEntity.ok(properties);
    }

}
