package com.propertyapp.property.controller;







import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.propertyapp.property.entity.AppUser;
import com.propertyapp.property.rep.AppUserRepository;
import com.propertyapp.property.service.CustomUserDetailsService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AppUserRepository appUserRepository;
    
    @Autowired
    CustomUserDetailsService customUserDetailsService;
    

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody AppUser appUser) {
        // Encode password before saving
        appUser.setPassword(passwordEncoder.encode(appUser.getPassword()));
        appUser.setRole("USER"); // Default role
        appUserRepository.save(appUser);
        return ResponseEntity.ok("User registered successfully");
    }

    @GetMapping("/login")
    public ResponseEntity<?> login(
            @RequestParam(required = true) String username,
            @RequestParam(required = true) String password) {
        try {
            // Load user details using the username
            UserDetails userDetails = customUserDetailsService.loadUserByUsername(username);

            // Validate the password
            if (passwordEncoder.matches(password, userDetails.getPassword())) {
                return ResponseEntity.ok("Login successful for user: " + username);
            } else {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Error: Invalid password");
            }
        } catch (UsernameNotFoundException e) {
            // Handle case where username is not found
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Error: " + e.getMessage());
        } catch (Exception e) {
            // Handle other unexpected errors
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error: " + e.getMessage());
        }
    }


}
