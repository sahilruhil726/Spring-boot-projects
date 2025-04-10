package com.propertyapp.property.controller;

import com.propertyapp.property.entity.AppUser;
import com.propertyapp.property.rep.AppUserRepository;
import com.propertyapp.property.response.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.time.LocalDateTime;
import java.util.Optional;

@RestController
@RequestMapping("/api/profile")
public class ProfileUpdateController {

    @Autowired
    private AppUserRepository appUserRepository;

    @PutMapping("/update")
    public ResponseEntity<ApiResponse<Object>> updateProfile(@RequestBody AppUser updatedUser, Principal principal) {
        String username = principal.getName();

        Optional<AppUser> optionalUser = appUserRepository.findByUsername(username);
        if (optionalUser.isEmpty()) {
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
}

