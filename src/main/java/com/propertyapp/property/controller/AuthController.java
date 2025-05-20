package com.propertyapp.property.controller;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.propertyapp.property.dto.RegisterRequestDTO;
import com.propertyapp.property.entity.AppUser;
import com.propertyapp.property.rep.AppUserRepository;
import com.propertyapp.property.response.ApiResponse;
import com.propertyapp.property.service.CustomUserDetailsService;
import com.propertyapp.property.service.ReferralService;
import com.propertyapp.property.serviceinterfc.EmailService;
import com.propertyapp.utility.JwtUtil;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	@Autowired
	private AppUserRepository appUserRepository;

	@Autowired
	CustomUserDetailsService customUserDetailsService;
	
	@Autowired
	private ReferralService referralService;


	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private AuthenticationManager authenticationManager;

	@Autowired
	private EmailService emailService;
	@Autowired
	private JwtUtil jwtUtil;

//	@PostMapping("/register")
//	public ResponseEntity<ApiResponse<Object>> registerUser(@RequestBody RegisterRequestDTO dto) {
//
//		if (dto.getUsername() == null || dto.getPassword() == null || dto.getRole() == null) {
//			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse<>(HttpStatus.BAD_REQUEST.value(),
//					"Username, password, and role are required.", LocalDateTime.now(), "Validation Error", null));
//		}
//
//		if ("ADMIN".equalsIgnoreCase(dto.getRole())) {
//			return ResponseEntity.status(HttpStatus.FORBIDDEN).body(new ApiResponse<>(HttpStatus.FORBIDDEN.value(),
//					"Admin registration is not allowed via public API.", LocalDateTime.now(), "Forbidden", null));
//		}
//
//		if (appUserRepository.findByUsername(dto.getUsername()).isPresent()) {
//			return ResponseEntity.status(HttpStatus.CONFLICT).body(new ApiResponse<>(HttpStatus.CONFLICT.value(),
//					"Username already exists.", LocalDateTime.now(), "Conflict", null));
//		}
//
//		// Create user
//		AppUser newUser = new AppUser();
//		newUser.setUsername(dto.getUsername());
//		newUser.setPassword(passwordEncoder.encode(dto.getPassword()));
//		newUser.setRole(dto.getRole().toUpperCase());
//		 if (dto.getReferralCode() != null) {
//		        referralService.processReferral(dto.getReferralCode(), newUser);
//		    }
//
//		if ("AGENT".equalsIgnoreCase(dto.getRole())) {
//			newUser.setApproved(false); // Agent requires approval
//
//			// Notify all admins
//			List<AppUser> adminList = appUserRepository.findByRoleIgnoreCase("ADMIN");
//
//			if (!adminList.isEmpty()) {
//				String subject = "New Agent Registration Awaiting Approval";
//				String body = String.format(
//						"A new agent '%s' has registered and is awaiting your approval.\n\nPlease log in to the admin dashboard to approve or reject the account.",
//						newUser.getUsername());
//
//				for (AppUser admin : adminList) {
//					emailService.sendEmail(admin.getUsername(), subject, body);
//				}
//			}
//
//		} else {
//			newUser.setApproved(true); // Regular users are approved by default
//		}
//
//		appUserRepository.save(newUser);
//
//		if (!newUser.isApproved()) {
//			return ResponseEntity.ok(new ApiResponse<>(HttpStatus.OK.value(),
//					"Registered successfully as AGENT. Awaiting admin approval.", LocalDateTime.now(), null, null));
//		}
//
//		String token = jwtUtil.generateToken(newUser.getUsername());
//
//		Map<String, Object> responseData = new HashMap<>();
//		responseData.put("userId", newUser.getId());
//		responseData.put("username", newUser.getUsername());
//		responseData.put("role", newUser.getRole());
//		responseData.put("token", token);
//
//		return ResponseEntity.ok(new ApiResponse<>(HttpStatus.OK.value(), "User registered successfully.",
//				LocalDateTime.now(), null, responseData));
//	}
	@PostMapping("/register")
	public ResponseEntity<ApiResponse<Object>> registerUser(@RequestBody RegisterRequestDTO dto) {

	    if (dto.getUsername() == null || dto.getPassword() == null || dto.getRole() == null) {
	        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse<>(HttpStatus.BAD_REQUEST.value(),
	                "Username, password, and role are required.", LocalDateTime.now(), "Validation Error", null));
	    }

	    if ("ADMIN".equalsIgnoreCase(dto.getRole())) {
	        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(new ApiResponse<>(HttpStatus.FORBIDDEN.value(),
	                "Admin registration is not allowed via public API.", LocalDateTime.now(), "Forbidden", null));
	    }

	    if (appUserRepository.findByUsername(dto.getUsername()).isPresent()) {
	        return ResponseEntity.status(HttpStatus.CONFLICT).body(new ApiResponse<>(HttpStatus.CONFLICT.value(),
	                "Username already exists.", LocalDateTime.now(), "Conflict", null));
	    }

	    // Step 1: Create user (without referral)
	    AppUser newUser = new AppUser();
	    newUser.setUsername(dto.getUsername());
	    newUser.setPassword(passwordEncoder.encode(dto.getPassword()));
	    newUser.setRole(dto.getRole().toUpperCase());

	    if ("AGENT".equalsIgnoreCase(dto.getRole())) {
	        newUser.setApproved(false); // Agent requires approval
	    } else {
	        newUser.setApproved(true); // Regular users are approved
	    }

	    // Save initially to get Mongo-generated ID
	    newUser = appUserRepository.save(newUser);

	    // Step 2: Process referral if code is provided
	    if (dto.getReferralCode() != null) {
	        referralService.processReferral(dto.getReferralCode(), newUser);
	        // Save again to update referredBy field
	        newUser = appUserRepository.save(newUser);
	    }

	    // Step 3: Notify Admin if agent
	    if (!newUser.isApproved()) {
	        List<AppUser> adminList = appUserRepository.findByRoleIgnoreCase("ADMIN");

	        if (!adminList.isEmpty()) {
	            String subject = "New Agent Registration Awaiting Approval";
	            String body = String.format(
	                    "A new agent '%s' has registered and is awaiting your approval.\n\nPlease log in to the admin dashboard to approve or reject the account.",
	                    newUser.getUsername());

	            for (AppUser admin : adminList) {
	                emailService.sendEmail(admin.getUsername(), subject, body);
	            }
	        }

	        return ResponseEntity.ok(new ApiResponse<>(HttpStatus.OK.value(),
	                "Registered successfully as AGENT. Awaiting admin approval.", LocalDateTime.now(), null, null));
	    }

	    // Generate JWT and return response
	    String token = jwtUtil.generateToken(newUser.getUsername());

	    Map<String, Object> responseData = new HashMap<>();
	    responseData.put("userId", newUser.getId());
	    responseData.put("username", newUser.getUsername());
	    responseData.put("role", newUser.getRole());
	    responseData.put("token", token);

	    return ResponseEntity.ok(new ApiResponse<>(HttpStatus.OK.value(), "User registered successfully.",
	            LocalDateTime.now(), null, responseData));
	}

	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody Map<String, String> request) {
	    try {
	        String username = request.get("username");
	        String password = request.get("password");

	        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(username, password));

	        AppUser user = appUserRepository.findByUsername(username)
	                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

	        if ("AGENT".equalsIgnoreCase(user.getRole()) && !user.isApproved()) {
	            Map<String, String> errorResponse = new HashMap<>();
	            errorResponse.put("error", "Your account is awaiting admin approval.");
	            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(errorResponse);
	        }

	        String token = jwtUtil.generateToken(username);

	        Map<String, Object> response = new HashMap<>();
	        response.put("userId", user.getId());
	        response.put("username", user.getUsername());
	        response.put("role", user.getRole());
	        response.put("token", token);

	        return ResponseEntity.ok(response);

	    } catch (Exception ex) {
	        Map<String, String> errorResponse = new HashMap<>();
	        errorResponse.put("error", "Invalid username or password");
	        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorResponse);
	    }
	}

	@PutMapping("/admin/approve/{userId}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<ApiResponse<String>> approveAgent(@PathVariable String userId) {
		AppUser agent = appUserRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));

		if (!"AGENT".equalsIgnoreCase(agent.getRole())) {
			return ResponseEntity.badRequest().body(new ApiResponse<>(HttpStatus.BAD_REQUEST.value(),
					"The user is not an AGENT.", LocalDateTime.now(), "Validation Error", null));
		}

		if (agent.isApproved()) {
			return ResponseEntity.status(HttpStatus.CONFLICT).body(new ApiResponse<>(HttpStatus.CONFLICT.value(),
					"Agent is already approved.", LocalDateTime.now(), "Conflict", null));
		}

		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		String username = authentication.getName();

		AppUser currentAdmin = appUserRepository.findByUsername(username)
				.orElseThrow(() -> new RuntimeException("Admin not found in DB."));

		agent.setApproved(true);
		agent.setApprovedByAdminId(currentAdmin.getId());
		appUserRepository.save(agent);

		String subject = "Agent Account Approved";
		String body = String.format(
				"Hello %s,\n\nCongratulations! Your agent account has been approved by the admin.\nYou can now log in and access your dashboard.\n\nThanks,\nSupport Team",
				agent.getUsername());
		emailService.sendEmail(agent.getUsername(), subject, body);

		return ResponseEntity.ok(new ApiResponse<>(HttpStatus.OK.value(), "Agent approved and notified via email.",
				LocalDateTime.now(), null, "Success"));
	}

	@PutMapping("/admin/reject/{userId}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<ApiResponse<String>> rejectAgent(@PathVariable String userId) {
		AppUser agent = appUserRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));

		if (!"AGENT".equalsIgnoreCase(agent.getRole())) {
			return ResponseEntity.badRequest().body(new ApiResponse<>(HttpStatus.BAD_REQUEST.value(),
					"The user is not an AGENT.", LocalDateTime.now(), "Validation Error", null));
		}

		if (agent.isApproved()) {
			return ResponseEntity.status(HttpStatus.CONFLICT).body(new ApiResponse<>(HttpStatus.CONFLICT.value(),
					"Agent is already approved. Cannot reject.", LocalDateTime.now(), "Conflict", null));
		}

		appUserRepository.delete(agent);

		String subject = "Agent Account Rejected";
		String body = String.format(
				"Hello %s,\n\nWe regret to inform you that your agent account request has been rejected by the admin.\nPlease contact support if you believe this was a mistake.\n\nRegards,\nSupport Team",
				agent.getUsername());
		emailService.sendEmail(agent.getUsername(), subject, body);

		return ResponseEntity.ok(new ApiResponse<>(HttpStatus.OK.value(), "Agent rejected and notified via email.",
				LocalDateTime.now(), null, "Success"));
	}

	@PostMapping("/admin/add")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<?> addNewAdmin(@RequestBody RegisterRequestDTO dto) {
		// Validate request fields
		if (dto.getUsername() == null || dto.getPassword() == null) {
			return ResponseEntity.badRequest().body("Username and password are required.");
		}

		// Check if user already exists
		if (appUserRepository.findByUsername(dto.getUsername()).isPresent()) {
			return ResponseEntity.status(HttpStatus.CONFLICT).body("An account with this username already exists.");
		}

		// Get current admin from security context
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		String username = auth.getName(); // returns the currently authenticated username
		AppUser currentAdmin = appUserRepository.findByUsername(username)
				.orElseThrow(() -> new RuntimeException("Admin not found in DB."));

		// Create new admin user
		AppUser newAdmin = new AppUser();
		newAdmin.setUsername(dto.getUsername());
		newAdmin.setPassword(passwordEncoder.encode(dto.getPassword()));
		newAdmin.setRole("ADMIN");
		newAdmin.setApproved(true); // Admins don't need approval
		newAdmin.setCreatedByAdminId(currentAdmin.getId());

		appUserRepository.save(newAdmin);

		String subject = "Admin Account Created";
		String body = String.format(
				"Hello %s,\n\nAn admin account has been created for you.\n\nUsername: %s\n\nYou can now log in and manage the system.\n\nRegards,\nAdmin Team",
				dto.getUsername(), dto.getUsername());
		emailService.sendEmail(dto.getUsername(), subject, body);

		return ResponseEntity.ok("New admin created and notified via email.");
	}

}
