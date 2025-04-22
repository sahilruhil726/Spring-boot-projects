package com.propertyapp.property.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.propertyapp.property.entity.AgentProfile;
import com.propertyapp.property.entity.AppUser;
import com.propertyapp.property.entity.Property;
import com.propertyapp.property.entity.PropertyUploadRequest;
import com.propertyapp.property.entity.UserPropertyStatsResponse;
import com.propertyapp.property.rep.AgentProfileRepository;
import com.propertyapp.property.rep.AppUserRepository;
import com.propertyapp.property.rep.PropertyRepository;
import com.propertyapp.property.response.ApiResponse;
import com.propertyapp.property.service.PropertyService;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private AppUserRepository appUserRepository;
    
    @Autowired
    private AgentProfileRepository agentProfileRepository;

    @Autowired
    private PropertyRepository propertyRepository;
    
    @Autowired
    private PropertyService propertyService;
   

    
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
    
    @DeleteMapping("/users/{userId}")
    public ResponseEntity<ApiResponse<String>> deleteUser(@PathVariable String userId) {
        if (!appUserRepository.existsById(userId)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(
                            404,
                            "User not found",
                            LocalDateTime.now(),
                            "User ID not present in database",
                            null
                    ));
        }

        appUserRepository.deleteById(userId);
        return ResponseEntity.ok(
                new ApiResponse<>(
                        200,
                        "User deleted successfully",
                        LocalDateTime.now(),
                        null,
                        "User with ID " + userId + " was deleted."
                )
        );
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
    
    @DeleteMapping("/agents/{agentId}")
    public ResponseEntity<?> deleteAgent(@PathVariable String agentId) {
        if (!agentProfileRepository.existsById(agentId)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
            		.body(new ApiResponse<>(
                            404,
                            "Agent not found",
                            LocalDateTime.now(),
                            "Agent ID not present in database",
                            null)
            				);
            		
        }

        agentProfileRepository.deleteById(agentId);
        return ResponseEntity.ok(new ApiResponse<>(
                200,
                "Agent deleted successfully",
                LocalDateTime.now(),
                null,
                "Agent with ID " + agentId + " was deleted."
        )
        		
        		);
    }
    
    @GetMapping("/properties")
    public ResponseEntity<List<Property>> getAllProperties() {
        List<Property> properties = propertyRepository.findAll();
        return ResponseEntity.ok(properties);
    }
    @PutMapping("/edit/{id}")
    @Operation(summary = "Admin update property", description = "Allows admin to update a property by ID")
    public ResponseEntity<?> updatePropertyByAdmin(
            @PathVariable String id,
            @Valid @RequestBody PropertyUploadRequest propertyUploadRequest) {
        
        Property updatedProperty = propertyService.updatePropertyByAdmin(id, propertyUploadRequest);
        return ResponseEntity.ok(updatedProperty); 
    }

    
    @DeleteMapping("/properties/{propertyId}")
    public ResponseEntity<ApiResponse<String>> deleteProperty(@PathVariable String propertyId) {
        boolean deleted = propertyService.deletePropertyById(propertyId);

        if (!deleted) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                    new ApiResponse<>(
                            404,
                            "Property not found",
                            LocalDateTime.now(),
                            "No property exists with the given ID",
                            null
                    )
            );
        }

        return ResponseEntity.ok(
                new ApiResponse<>(
                        200,
                        "Property deleted successfully",
                        LocalDateTime.now(),
                        null,
                        "Property with ID " + propertyId + " was deleted."
                )
        );
    }

    
    @GetMapping("/user-stats/{userId}")
    @Operation(summary = "Get user property stats", description = "Returns username, property upload count, and total property views")
    public ResponseEntity<ApiResponse<UserPropertyStatsResponse>> getUserPropertyStats(@PathVariable String userId) {
        UserPropertyStatsResponse response = propertyService.getUserPropertyStats(userId);

        return ResponseEntity.ok(new ApiResponse<>(
                HttpStatus.OK.value(),
                "User stats fetched successfully",
                LocalDateTime.now(),
                null,
                response
        ));
    }


}

