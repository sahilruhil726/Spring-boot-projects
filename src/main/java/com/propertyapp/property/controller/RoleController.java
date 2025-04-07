package com.propertyapp.property.controller;



import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.propertyapp.property.entity.AppUser;
import com.propertyapp.property.rep.AppUserRepository;


@RestController
@RequestMapping("/api/user")
public class RoleController {

    @Autowired
    private AppUserRepository appUserRepository;

    @GetMapping("/role")
    public ResponseEntity<?> getUserRoleFromToken() {
        // Extract the username from the SecurityContext (from the JWT)
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        System.out.println("Username from token: " + username);

        // Fetch user by username
        Optional<AppUser> userOpt = appUserRepository.findByUsername(username);

        if (userOpt.isPresent()) {
            AppUser user = userOpt.get();
            return ResponseEntity.ok().body(user.getRole());
        } else {
            return ResponseEntity.status(404).body("User not found");
        }
    }
}

