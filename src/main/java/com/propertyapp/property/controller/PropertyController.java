package com.propertyapp.property.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.propertyapp.dto.PropertyUploadRequest;
import com.propertyapp.property.entity.Property;
import com.propertyapp.property.service.PropertyService;

import jakarta.validation.Valid;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/properties")
public class PropertyController {

    @Autowired
    private PropertyService propertyService;

    @GetMapping("/search")
    public List<Property> searchProperties(
            @RequestParam String city,
            @RequestParam(required = false) String area,
            @RequestParam(required = false) String sector) {

        return propertyService.searchProperties(city, area, sector);
    }
    @PostMapping("/upload")
    public ResponseEntity<String> uploadProperty(@Valid @RequestBody PropertyUploadRequest propertyUploadRequest) {
        // Call service to handle the upload
        propertyService.uploadProperty(propertyUploadRequest);
        return ResponseEntity.ok("Property uploaded successfully.");
    }
}
