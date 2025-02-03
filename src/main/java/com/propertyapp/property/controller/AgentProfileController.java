package com.propertyapp.property.controller;




import com.propertyapp.property.entity.AgentProfile;
import com.propertyapp.property.response.ApiResponse;
import com.propertyapp.property.service.AgentProfileService;

import jakarta.validation.Valid;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/agents")
public class AgentProfileController {

    @Autowired
    private AgentProfileService agentProfileService;

    // Create a new agent profile
    @PostMapping("/create")
    public ResponseEntity<ApiResponse<AgentProfile>> createAgentProfile(@Valid @RequestBody AgentProfile profile) {
        AgentProfile createdProfile = agentProfileService.createProfile(profile);
        return ResponseEntity.ok(new ApiResponse<>(
                HttpStatus.OK.value(),
                "Profile created successfully",
                LocalDateTime.now(),
                null,
                createdProfile
        ));
    }

   
    @PutMapping("/{id}/update")
    public ResponseEntity<AgentProfile> updateAgentProfile(
            @PathVariable String id,
            @Valid @RequestBody AgentProfile profile) {
        AgentProfile updatedProfile = agentProfileService.updateProfile(id, profile);
        return ResponseEntity.ok(updatedProfile);
    }
}
