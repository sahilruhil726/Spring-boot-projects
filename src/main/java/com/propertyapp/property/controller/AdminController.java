package com.propertyapp.property.controller;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.propertyapp.property.dto.AdminUploadPropertiesDto;
import com.propertyapp.property.dto.AgentPropertyStatsDTO;
import com.propertyapp.property.dto.AppUserResponseDTO;
import com.propertyapp.property.dto.AppUserUpdateDTO;
import com.propertyapp.property.dto.ReferralStatsResponse;
import com.propertyapp.property.entity.AdminUploadProperties;
import com.propertyapp.property.entity.AppUser;
import com.propertyapp.property.entity.Property;
import com.propertyapp.property.entity.PropertyUploadRequest;
import com.propertyapp.property.entity.UserPropertyStatsResponse;
import com.propertyapp.property.exception.CustomAppException;
import com.propertyapp.property.rep.AppUserRepository;
import com.propertyapp.property.rep.PropertyRepository;
import com.propertyapp.property.response.ApiResponse;
import com.propertyapp.property.service.AdminUploadPropertiesService;
import com.propertyapp.property.service.AppUserService;
import com.propertyapp.property.service.PropertyService;

import io.swagger.v3.oas.annotations.Operation;
import javax.validation.Valid;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private AppUserRepository appUserRepository;

    @Autowired
    private PropertyRepository propertyRepository;
    
    @Autowired
    private PropertyService propertyService;
    
    
    @Autowired
    private AppUserService appUserService;
    
    @Autowired
    private AdminUploadPropertiesService service;
    
    @PostMapping("/uploadProperties")
    public ResponseEntity<ApiResponse<?>> addproperty(@RequestBody AdminUploadPropertiesDto upload) {
        AdminUploadPropertiesDto save = service.addproperty(upload);
 
        ApiResponse<AdminUploadPropertiesDto> response = new ApiResponse<>();
        response.setCode(200);
        response.setMessage("Property uploaded successfully");
        response.setError(null);
        response.setData(save);
 
        return ResponseEntity.ok(response);
    }
   
    @GetMapping("/allProperties")
    public ResponseEntity<ApiResponse<?>> getAdminUploadProperties() {
        List<AdminUploadPropertiesDto> properties = service.getAllProperties();
 
        ApiResponse<List<AdminUploadPropertiesDto>> response = new ApiResponse<>();
        response.setCode(200);
        response.setMessage("Properties fetched successfully");
        response.setData(properties);
 
        return ResponseEntity.ok(response);
    }

    
    @GetMapping("/users")
    @Operation(summary = "Get all users", description = "Fetches all users with the role USER")
    public ResponseEntity<ApiResponse<List<AppUserResponseDTO>>> getAllUsers() {
        // Fetch all users with role "USER"
        List<AppUser> users = appUserRepository.findByRoleIgnoreCase("USER");

        if (users.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                    new ApiResponse<>(HttpStatus.NOT_FOUND.value(), "No users found", LocalDateTime.now(), null, null));
        }

        List<AppUserResponseDTO> responseDTOList = users.stream().map(user -> {
            AppUserResponseDTO responseDTO = new AppUserResponseDTO();
            responseDTO.setId(user.getId());
            responseDTO.setUsername(user.getUsername());
            responseDTO.setRole(user.getRole());
            responseDTO.setApproved(user.isApproved());
            return responseDTO;
        }).collect(Collectors.toList());

        return ResponseEntity.ok(new ApiResponse<>(
                HttpStatus.OK.value(),
                "Users fetched successfully",
                LocalDateTime.now(),
                null,
                responseDTOList
        ));
    }
    
    @GetMapping("/users/{id}")
    @Operation(summary = "Get user by ID", description = "Allows user to fetch their own data or admin to fetch any user's data")
    public ResponseEntity<ApiResponse<AppUserResponseDTO>> getUserById(
            @PathVariable String id,
            @RequestHeader("requesterId") String requesterId,
            @RequestHeader("requesterRole") String requesterRole) {

        AppUserResponseDTO userDto = appUserService.getUserById(id, requesterId, requesterRole);

        return ResponseEntity.ok(
            new ApiResponse<>(
                HttpStatus.OK.value(),
                "User fetched successfully",
                LocalDateTime.now(),
                null,
                userDto
            )
        );
    }


    
    @PutMapping("/users/update")
    @Operation(summary = "Update multiple users", description = "Updates name, phone, and password for multiple users with role USER")
    public ResponseEntity<ApiResponse<String>> updateUsers(@RequestBody List<AppUserUpdateDTO> updateDTOList) {

        List<String> updatedUsers = new ArrayList<>();

        for (AppUserUpdateDTO updateDTO : updateDTOList) {
            Optional<AppUser> userOptional = appUserRepository.findByUsername(updateDTO.getName());

            if (!userOptional.isPresent()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                        new ApiResponse<>(HttpStatus.NOT_FOUND.value(), "User not found", LocalDateTime.now(), null, null));
            }

            AppUser user = userOptional.get();

            // Restrict to users with role USER
            if (!"USER".equalsIgnoreCase(user.getRole())) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN).body(
                        new ApiResponse<>(HttpStatus.FORBIDDEN.value(), "Only user users can be updated", LocalDateTime.now(), null, null));
            }

            // Update user fields
            if (updateDTO.getName() != null) {
                user.setUsername(updateDTO.getName());
            }
            if (updateDTO.getPhone() != null) {
                user.setMobilenumber(updateDTO.getPhone());
            }

            appUserRepository.save(user);
            updatedUsers.add(user.getUsername());
        }

        return ResponseEntity.ok(new ApiResponse<>(
                HttpStatus.OK.value(),
                "Users updated successfully: " + String.join(", ", updatedUsers),
                LocalDateTime.now(),
                null,
                null
        ));
    }

    
    @DeleteMapping("/users/{id}")
    @Operation(summary = "Delete user account", description = "Allows self-deletion or deletion by admin")
    public ResponseEntity<ApiResponse<Void>> deleteUser(
            @PathVariable String id,
            @RequestHeader("requesterId") String requesterId,
            @RequestHeader("requesterRole") String requesterRole) {

        appUserService.deleteUser(id, requesterId, requesterRole);

        return ResponseEntity.ok(
            new ApiResponse<>(
                HttpStatus.OK.value(),
                "User deleted successfully",
                LocalDateTime.now(),
                null,
                null
            )
        );
    }



    
    @GetMapping("/admin/agents")
    @Operation(summary = "Get all agents", description = "Returns list of users with agent role")
    public ResponseEntity<ApiResponse<List<AppUserResponseDTO>>> getAllAgents() {
        List<AppUserResponseDTO> agents = appUserService.getAllAgents();
        return ResponseEntity.ok(new ApiResponse<>(
                HttpStatus.OK.value(),
                "Agents fetched successfully",
                LocalDateTime.now(),
                null,
                agents
        ));
    }

    
    @PutMapping("/admin/update-user/{userId}")
    @Operation(summary = "Update agent info", description = "Updates name, phone, and password for an agent only")
    public ResponseEntity<ApiResponse<String>> updateAgentUser(
            @PathVariable String userId,
            @RequestBody AppUserUpdateDTO updateDTO) {

        Optional<AppUser> userOptional = appUserRepository.findById(userId);

        if (!userOptional.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                    new ApiResponse<>(HttpStatus.NOT_FOUND.value(), "User not found", LocalDateTime.now(), null, null));
        }

        AppUser user = userOptional.get();

        // Restrict to users with role AGENT
        if (!"AGENT".equalsIgnoreCase(user.getRole())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(
                    new ApiResponse<>(HttpStatus.FORBIDDEN.value(), "Only agent users can be updated", LocalDateTime.now(), null, null));
        }

        if (updateDTO.getName() != null) {
            user.setUsername(updateDTO.getName());
        }

        if (updateDTO.getPhone() != null) {
            user.setMobilenumber(updateDTO.getPhone());
        }

       

        appUserRepository.save(user);

        return ResponseEntity.ok(new ApiResponse<>(
                HttpStatus.OK.value(),
                "Agent updated successfully",
                LocalDateTime.now(),
                null,
                null
        ));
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
    @GetMapping("/admin/user-stats/{userId}")
    @Operation(
        summary = "Get user property stats (Admin Access)",
        description = "Allows admin to view any user's property upload count, view count, and finalized sales"
    )
    public ResponseEntity<ApiResponse<UserPropertyStatsResponse>> getUserStatsForAdmin(
            @PathVariable String userId,
            @RequestHeader("requesterRole") String requesterRole) {

        if (!"ADMIN".equalsIgnoreCase(requesterRole)) {
            throw new CustomAppException("Access denied. Only admin can access this endpoint.", HttpStatus.FORBIDDEN);
        }

        UserPropertyStatsResponse response = propertyService.getUserPropertyStats(userId);

        return ResponseEntity.ok(new ApiResponse<>(
                HttpStatus.OK.value(),
                "User stats fetched successfully",
                LocalDateTime.now(),
                null,
                response
        ));
    }



    
    @GetMapping("/agent-stats")
    @Operation(summary = "Get property stats of all agents", description = "Returns stats for all users with agent role")
    public ResponseEntity<ApiResponse<List<UserPropertyStatsResponse>>> getAllAgentStats() {
        List<UserPropertyStatsResponse> responses = propertyService.getAllAgentPropertyStats();

        return ResponseEntity.ok(new ApiResponse<>(
                HttpStatus.OK.value(),
                "Agent stats fetched successfully",
                LocalDateTime.now(),
                null,
                responses
        ));
    }

  
    @GetMapping("/agent-property-stats/{agentId}")
    @Operation(summary = "Get property details and view counts for a specific agent")
    public ResponseEntity<ApiResponse<AgentPropertyStatsDTO>> getAgentPropertyStats(@PathVariable String agentId) {
        AgentPropertyStatsDTO stats = propertyService.getAgentPropertyStats(agentId);
        return ResponseEntity.ok(new ApiResponse<>(
            HttpStatus.OK.value(),
            "Agent property stats fetched successfully",
            LocalDateTime.now(),
            null,
            stats
        ));
    }



}

