package com.propertyapp.property.controller;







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
    public ResponseEntity<?> registerUser(@RequestBody AppUser appUser, @RequestParam(required = false) String referralLink) {
        if (appUser.getUsername() == null || appUser.getPassword() == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Username and password are required.");
        }

        if (appUserRepository.findByUsername(appUser.getUsername()).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("Username already exists.");
        }
        String role = appUser.getRole(); // Extract role from request
        if (role == null || role.isEmpty()) {
            role = "USER"; // Default to USER
        } else if (!role.equalsIgnoreCase("USER") && !role.equalsIgnoreCase("AGENT")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Invalid role. Allowed roles are USER or AGENT.");
        }
        if (referralLink != null) {
            referralService.markReferralAsSuccessful(referralLink, appUser.getId());
        }

        

        appUser.setPassword(passwordEncoder.encode(appUser.getPassword()));
        appUser.setRole(role.toUpperCase());
        appUserRepository.save(appUser);
        return ResponseEntity.ok("User registered successfully.");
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
