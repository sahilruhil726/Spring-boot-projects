package com.propertyapp.property.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.propertyapp.property.dto.AppUserResponseDTO;
import com.propertyapp.property.entity.AppUser;
import com.propertyapp.property.exception.CustomAppException;
import com.propertyapp.property.rep.AppUserRepository;
import com.propertyapp.property.service.AppUserService;

@RestController
@RequestMapping("/api/users")
public class AppUserController {

	@Autowired
	private AppUserService appUserService;
	@Autowired
	AppUserRepository appUserRepository;

	@GetMapping("/{id}")
	@PreAuthorize("hasAnyRole('USER', 'AGENT', 'ADMIN')")
	public ResponseEntity<?> getUser(@PathVariable String id, Authentication authentication) {
	    try {
	        org.springframework.security.core.userdetails.User userPrincipal =
	                (org.springframework.security.core.userdetails.User) authentication.getPrincipal();

	        AppUser currentUser = appUserRepository.findByUsername(userPrincipal.getUsername())
	                .orElseThrow(() -> new CustomAppException("Authenticated user not found", HttpStatus.UNAUTHORIZED));

	        return ResponseEntity.ok(appUserService.getUserById(id, currentUser.getId(), currentUser.getRole()));

	    } catch (CustomAppException e) {
	        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Something went wrong: " + e.getMessage());
	    } catch (Exception e) {
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Internal server error occurred.");
	    }
	}


	@GetMapping("/")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<?> getAllUsers() {
		try {
			List<AppUserResponseDTO> users = appUserService.getAllUsers();
			if (users.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No users found.");
			}
			return ResponseEntity.ok(users);
		} catch (CustomAppException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Something went wrong: " + e.getMessage());
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Internal server error occurred.");
		}
	}

	@GetMapping("/unapproved")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<?> getUnapprovedUsers() {
		try {
			List<AppUserResponseDTO> unapprovedUsers = appUserService.getUnapprovedUsers();
			if (unapprovedUsers.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No unapproved users found.");
			}
			return ResponseEntity.ok(unapprovedUsers);
		} catch (CustomAppException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Something went wrong: " + e.getMessage());
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Internal server error occurred.");
		}
	}

	@PutMapping("/{id}")
	@PreAuthorize("hasAnyRole('USER', 'AGENT', 'ADMIN')")
	public ResponseEntity<?> updateUser(@PathVariable String id, @RequestBody AppUserResponseDTO dto,
			Authentication authentication) {
		try {
			org.springframework.security.core.userdetails.User userPrincipal = (org.springframework.security.core.userdetails.User) authentication
					.getPrincipal();

			AppUser currentUser = appUserRepository.findByUsername(userPrincipal.getUsername())
					.orElseThrow(() -> new CustomAppException("Authenticated user not found", HttpStatus.UNAUTHORIZED));

			return ResponseEntity.ok(appUserService.updateUser(id, dto, currentUser.getId(), currentUser.getRole()));
		} catch (CustomAppException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Something went wrong: " + e.getMessage());
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Internal server error occurred.");
		}
	}

	@DeleteMapping("/{id}")
	@PreAuthorize("hasAnyRole('USER', 'AGENT', 'ADMIN')")
	public ResponseEntity<?> deleteUser(@PathVariable String id, Authentication authentication) {
		try {
			org.springframework.security.core.userdetails.User userPrincipal = (org.springframework.security.core.userdetails.User) authentication
					.getPrincipal();

			AppUser currentUser = appUserRepository.findByUsername(userPrincipal.getUsername())
					.orElseThrow(() -> new CustomAppException("Authenticated user not found", HttpStatus.UNAUTHORIZED));

			appUserService.deleteUser(id, currentUser.getId(), currentUser.getRole());

			return ResponseEntity.ok("User deleted successfully.");
		} catch (CustomAppException e) {
			return ResponseEntity.status(e.getStatus()).body(e.getMessage());
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Internal server error occurred.");
		}
	}

}
