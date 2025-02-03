package com.propertyapp.property.controller;







import java.time.LocalDateTime;
import java.util.HashMap;

import java.util.Map;

import javax.naming.AuthenticationException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.propertyapp.dto.JwtUtil;
import com.propertyapp.property.entity.AppUser;
import com.propertyapp.property.rep.AppUserRepository;
import com.propertyapp.property.response.ApiResponse;
import com.propertyapp.property.service.CustomUserDetailsService;
import com.propertyapp.property.service.ReferralService;


@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AppUserRepository appUserRepository;
    
    @Autowired
    CustomUserDetailsService customUserDetailsService;
    
    @Autowired
    ReferralService referralService;
    

    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private AuthenticationManager authenticationManager;
    
    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<Object>> registerUser(
            @RequestBody AppUser appUser, 
            @RequestParam(required = false) String referralLink) {

        // Validate username and password
        if (appUser.getUsername() == null || appUser.getPassword() == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse<>(
                            HttpStatus.BAD_REQUEST.value(),
                            "Username and password are required.",
                            LocalDateTime.now(),
                            "Validation Error",
                            null
                    ));
        }

        // Check if the username already exists
        if (appUserRepository.findByUsername(appUser.getUsername()).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(new ApiResponse<>(
                            HttpStatus.CONFLICT.value(),
                            "Username already exists.",
                            LocalDateTime.now(),
                            "Conflict Error",
                            null
                    ));
        }

        // Validate role
        String role = appUser.getRole();
        if (role == null || role.isEmpty()) {
            role = "USER"; // Default to USER
        } else if (!role.equalsIgnoreCase("USER") && !role.equalsIgnoreCase("AGENT")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse<>(
                            HttpStatus.BAD_REQUEST.value(),
                            "Invalid role. Allowed roles are USER or AGENT.",
                            LocalDateTime.now(),
                            "Validation Error",
                            null
                    ));
        }

        // Handle referral link
        if (referralLink != null) {
            referralService.markReferralAsSuccessful(referralLink, appUser.getId());
        }

        // Save the user
        appUser.setPassword(passwordEncoder.encode(appUser.getPassword()));
        appUser.setRole(role.toUpperCase());
        appUserRepository.save(appUser);

        // Return a success response
        return ResponseEntity.ok(new ApiResponse<>(
                HttpStatus.OK.value(),
                "User registered successfully.",
                LocalDateTime.now(),
                null,
                appUser // Return the registered user as data
        ));
    }


    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> request) {
        try {
            String username = request.get("username");
            String password = request.get("password");

            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(username, password)
            );

            String token = jwtUtil.generateToken(username);
            Map<String, String> response = new HashMap<>();
            response.put("token", token);
            return ResponseEntity.ok(response);

        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Invalid username or password"));
        }
    }

}
