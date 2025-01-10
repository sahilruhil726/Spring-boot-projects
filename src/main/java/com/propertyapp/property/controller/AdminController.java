package com.propertyapp.property.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.propertyapp.property.entity.AgentProfile;
import com.propertyapp.property.entity.AppUser;
import com.propertyapp.property.entity.Property;
import com.propertyapp.property.rep.AgentProfileRepository;
import com.propertyapp.property.rep.AppUserRepository;
import com.propertyapp.property.rep.PropertyRepository;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private AppUserRepository appUserRepository;
    
    @Autowired
    private AgentProfileRepository agentProfileRepository;

    @Autowired
    private PropertyRepository propertyRepository;
   

    
    @GetMapping("/users")
    public ResponseEntity<List<AppUser>> getAllUsers() {
        return ResponseEntity.ok(appUserRepository.findAll());
    }

    
    @GetMapping("/users/{id}")
    public ResponseEntity<AppUser> getUserById(@PathVariable String id) {
        return appUserRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(null));
    }

    
    @PutMapping("/users/{id}")
    public ResponseEntity<AppUser> updateUser(@PathVariable String id, @RequestBody AppUser updatedUser) {
        return appUserRepository.findById(id)
                .map(user -> {
                    user.setUsername(updatedUser.getUsername());
                    
                    user.setRole(updatedUser.getRole());
                    return ResponseEntity.ok(appUserRepository.save(user));
                })
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(null));
    }
    @GetMapping("/agents")
    public ResponseEntity<List<AgentProfile>> getAllAgents() {
        List<AgentProfile> agents = agentProfileRepository.findAll();
        return ResponseEntity.ok(agents);
    }

    @GetMapping("/agents/{id}")
    public ResponseEntity<AgentProfile> getAgentById(@PathVariable String id) {
        return agentProfileRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    
    @PutMapping("/agents/{id}")
    public ResponseEntity<AgentProfile> updateAgent(@PathVariable String id, @RequestBody AgentProfile updatedProfile) {
        return agentProfileRepository.findById(id)
                .map(agentProfile -> {
                    agentProfile.setName(updatedProfile.getName());
                    agentProfile.setContactInfo(updatedProfile.getContactInfo());
                    agentProfile.setService(updatedProfile.getService());
                    AgentProfile savedProfile = agentProfileRepository.save(agentProfile);
                    return ResponseEntity.ok(savedProfile);
                })
                .orElse(ResponseEntity.notFound().build());
    }
    @GetMapping("/properties")
    public ResponseEntity<List<Property>> getAllProperties() {
        List<Property> properties = propertyRepository.findAll();
        return ResponseEntity.ok(properties);
    }
    @PutMapping("/properties/{id}")
    public ResponseEntity<Property> updateProperty(@PathVariable String id, @RequestBody Property updatedProperty) {
        
        Property existingProperty = propertyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Property not found with ID: " + id));

        
        existingProperty.setCity(updatedProperty.getCity());
        existingProperty.setArea(updatedProperty.getArea());
        existingProperty.setSector(updatedProperty.getSector());
        existingProperty.setAddress(updatedProperty.getAddress());
        existingProperty.setDescription(updatedProperty.getDescription());
        existingProperty.setImages(updatedProperty.getImages());
        existingProperty.setAgentContact(updatedProperty.getAgentContact());

        
        Property savedProperty = propertyRepository.save(existingProperty);
        return ResponseEntity.ok(savedProperty);
    }
    
}

