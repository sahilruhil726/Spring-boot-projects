package com.propertyapp.property.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.propertyapp.property.entity.Property;
import com.propertyapp.property.entity.PropertyUploadRequest;
import com.propertyapp.property.service.PropertyService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;


@RestController
@RequestMapping("/api/properties")
@Tag(name = "Property Controller", description = "APIs for managing properties")
public class PropertyController {

    @Autowired
    private PropertyService propertyService;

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
        // Call service to handle the upload
    	 propertyService.uploadProperty(propertyUploadRequest);
        return ResponseEntity.ok("Property saved sucessfully");
    }
}
