package com.propertyapp.property.controller;

import com.propertyapp.property.entity.AppUser;
import com.propertyapp.property.rep.AppUserRepository;
import com.propertyapp.property.response.ApiResponse;
import com.propertyapp.property.serviceinterfc.EmailService;

import io.swagger.v3.oas.annotations.Operation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/profile")
public class ProfileUpdateController {

    @Autowired
    private AppUserRepository appUserRepository;
    
    @Autowired
	private EmailService emailService;

    @PutMapping("/update")
    public ResponseEntity<ApiResponse<Object>> updateProfile(@RequestBody AppUser updatedUser, Principal principal) {
        String username = principal.getName();

        Optional<AppUser> optionalUser = appUserRepository.findByUsername(username);
        if (!optionalUser.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(HttpStatus.NOT_FOUND.value(), "User not found", LocalDateTime.now(), "Not Found", null));
        }

        AppUser existingUser = optionalUser.get();

        if (updatedUser.getEmail() != null) {
            existingUser.setEmail(updatedUser.getEmail());
        }

        if (updatedUser.getMobilenumber() != null) {
            existingUser.setMobilenumber(updatedUser.getMobilenumber());
        }

        if (updatedUser.getUsername() != null) {
            existingUser.setUsername(updatedUser.getUsername());
        }

        if (updatedUser.getRole() != null) {
            existingUser.setRole(updatedUser.getRole());
        }
        
        if (updatedUser.getServiceType() != null) {
            existingUser.setServiceType(updatedUser.getServiceType());
        }

        appUserRepository.save(existingUser);

        return ResponseEntity.ok(new ApiResponse<>(
                HttpStatus.OK.value(),
                "Profile updated successfully",
                LocalDateTime.now(),
                null,
                existingUser
        ));
    }
    @PostMapping("/join-agent/{userId}")
    @Operation(summary = "Join as Agent", description = "Submit a request to join as an agent")
    public ResponseEntity<ApiResponse<Object>> joinAsAgentRequest(@PathVariable String userId) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();

        Optional<AppUser> userOpt = appUserRepository.findByUsername(username);
        if (!userOpt.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(HttpStatus.NOT_FOUND.value(), "User not found", LocalDateTime.now(), null, null));
        }

        AppUser user = userOpt.get();

        if (!user.getId().equals(userId)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new ApiResponse<>(HttpStatus.UNAUTHORIZED.value(),
                            "You are not authorized to perform this action", LocalDateTime.now(), "Unauthorized", null));
        }

        if (!"USER".equalsIgnoreCase(user.getRole())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse<>(HttpStatus.BAD_REQUEST.value(),
                            "Only users can request to become agents", LocalDateTime.now(), "Invalid Role", null));
        }

        // Update user role and approval status
        user.setRole("AGENT");
        user.setApproved(false);
        appUserRepository.save(user);

        // Notify all admins
        List<AppUser> adminList = appUserRepository.findByRoleIgnoreCase("ADMIN");

        if (!adminList.isEmpty()) {
            String subject = "Agent Request Awaiting Approval";
            String body = String.format(
                    "User '%s' has requested to become an agent.\n\nPlease log in to the admin dashboard to approve or reject the request.",
                    user.getUsername());

            for (AppUser admin : adminList) {
                emailService.sendEmail(admin.getUsername(), subject, body);
            }
        }

        return ResponseEntity.ok(new ApiResponse<>(HttpStatus.OK.value(),
                "Your request to become an agent has been submitted. Awaiting admin approval.",
                LocalDateTime.now(), null, null));
    }



}

