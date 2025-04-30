package com.propertyapp.property.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import com.propertyapp.property.dto.PropertyWithStatusDTO;
import com.propertyapp.property.entity.AppUser;
import com.propertyapp.property.entity.Property;
import com.propertyapp.property.entity.PropertyUploadRequest;
import com.propertyapp.property.rep.AppUserRepository;
import com.propertyapp.property.response.ApiResponse;
import com.propertyapp.property.service.PropertyService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import javax.validation.Valid;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/properties")
@Tag(name = "Property Controller", description = "APIs for managing properties")
public class PropertyController {

	@Autowired
	private PropertyService propertyService;

	@Autowired
	private AppUserRepository appUserRepository;

	@GetMapping("/search")
	@Operation(summary = "Search properties", description = "Search properties by city, area, or sector")
	public List<Property> searchProperties(@RequestParam String city, @RequestParam(required = false) String area,
			@RequestParam(required = false) String sector) {
		return propertyService.searchProperties(city, area, sector);
	}

	@PostMapping("/upload")
	@Operation(summary = "Add property", description = "Add a new property to the system")
	public ResponseEntity<?> uploadProperty(@Valid @RequestBody PropertyUploadRequest propertyUploadRequest) {
		String username = SecurityContextHolder.getContext().getAuthentication().getName();
		// Get user ID from DB using username
		Optional<AppUser> userOpt = appUserRepository.findByUsername(username);
		if (!userOpt.isPresent()) {
			return ResponseEntity.status(404)
					.body(new ApiResponse<>(404, "User not found", LocalDateTime.now(), "Authentication Error", null));
		}

		String userId = userOpt.get().getId();
		Property savedproperty = propertyService.uploadProperty(propertyUploadRequest, userId);
		return ResponseEntity.ok(savedproperty);
	}

	@GetMapping("/{propertyId}")
	public ResponseEntity<Property> getPropertyDetails(@PathVariable String propertyId) {
		String username = SecurityContextHolder.getContext().getAuthentication().getName();
		Optional<AppUser> userOpt = appUserRepository.findByUsername(username);

		if (!userOpt.isPresent()) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
		}

		String userId = userOpt.get().getId();

		Property property = propertyService.getPropertyByIdAndTrackView(propertyId, userId);
		return ResponseEntity.ok(property);
	}

	@GetMapping("/user/{userId}")
	@Operation(summary = "Get properties by user ID", description = "Returns all properties uploaded by a specific user with their sold status")
	public ResponseEntity<List<PropertyWithStatusDTO>> getPropertiesByUserId(@PathVariable String userId) {
		List<PropertyWithStatusDTO> propertiesWithStatus = propertyService.getPropertiesByUserId(userId);

		return ResponseEntity.ok(propertiesWithStatus);
	}

	@PutMapping("/salefinalize/{propertyId}")
	@Operation(summary = "Finalize sale of property", description = "Marks the property as sold by the agent or admin who uploaded it")
	public ResponseEntity<Map<String, Object>> finalizeSale(
	        @PathVariable String propertyId,
	        @RequestBody Map<String, String> request) {

	    String currentUserId = request.get("userId");
	    boolean isSaleFinalized = propertyService.finalizeSale(propertyId, currentUserId);

	    Map<String, Object> response = new HashMap<>();
	    
	    if (isSaleFinalized) {
	        response.put("status", "success");
	        response.put("message", "Property sale finalized successfully.");
	        return ResponseEntity.ok(response);
	    } else {
	        response.put("status", "error");
	        response.put("message", "Unauthorized: Only the agent who uploaded the property or an admin can finalize the sale.");
	        return ResponseEntity.status(403).body(response);
	    }
	}


}
