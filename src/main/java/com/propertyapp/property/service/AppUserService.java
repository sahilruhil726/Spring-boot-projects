package com.propertyapp.property.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.propertyapp.property.dto.AppUserResponseDTO;
import com.propertyapp.property.dto.AppUserUpdateDTO;
import com.propertyapp.property.entity.AppUser;
import com.propertyapp.property.exception.CustomAppException;
import com.propertyapp.property.mapper.AppUserMapper;
import com.propertyapp.property.rep.AppUserRepository;

@Service
public class AppUserService {

	@Autowired
	private AppUserRepository appUserRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private AppUserMapper mapper;

	public AppUserResponseDTO getUserById(String id, String requesterId, String requesterRole) {
	    if (!requesterId.equals(id) && !"ADMIN".equalsIgnoreCase(requesterRole)) {
	        throw new CustomAppException("Not authorized to access this user", HttpStatus.FORBIDDEN);
	    }

	    AppUser user = appUserRepository.findById(id)
	            .orElseThrow(() -> new CustomAppException("User not found", HttpStatus.NOT_FOUND));

	    return mapper.toDto(user);
	}


	public List<AppUserResponseDTO> getAllUsers() {
		return appUserRepository.findAll().stream().map(mapper::toDto).collect(Collectors.toList());
	}
	public AppUserResponseDTO updateUser(String id, AppUserResponseDTO dto, String requesterId, String requesterRole) {
	    AppUser user = appUserRepository.findById(id)
	            .orElseThrow(() -> new CustomAppException("User not found", HttpStatus.NOT_FOUND));

	    boolean isSelfUpdate = requesterId.equals(user.getId());

	    if (!isSelfUpdate && !"ADMIN".equals(requesterRole)) {
	        throw new CustomAppException("Not authorized to update this account", HttpStatus.FORBIDDEN);
	    }

	    // Check if username is being updated and already exists for another user
	    if (dto.getUsername() != null && !dto.getUsername().equals(user.getUsername())) {
	        Optional<AppUser> existingUser = appUserRepository.findByUsername(dto.getUsername());
	        if (existingUser.isPresent() && !existingUser.get().getId().equals(user.getId())) {
	            throw new CustomAppException("This username is already used by another account. Please try a different one.",
	                    HttpStatus.CONFLICT);
	        }
	        user.setUsername(dto.getUsername());
	    }

	    // Handle role logic
	    if (!"ADMIN".equals(requesterRole)) {
	        if (dto.getRole() != null && !dto.getRole().equals(user.getRole())) {
	            dto.setRole(user.getRole()); // Prevent role change
	            user.setApproved(false);     // Mark as unapproved if attempted
	        }
	    } else {
	        if (dto.getRole() != null) {
	            user.setRole(dto.getRole());
	        }
	    }

	    if ("ADMIN".equals(requesterRole)) {
	        user.setApproved(dto.isApproved());
	    }

	    return mapper.toDto(appUserRepository.save(user));
	}

	public void deleteUser(String id, String requesterId, String requesterRole) {
	    AppUser user = appUserRepository.findById(id)
	            .orElseThrow(() -> new CustomAppException("User not found", HttpStatus.NOT_FOUND));

	    boolean isSelfDelete = requesterId.equals(user.getId());

	    if (!isSelfDelete && !"ADMIN".equalsIgnoreCase(requesterRole)) {
	        throw new CustomAppException("Not authorized to delete this account", HttpStatus.FORBIDDEN);
	    }

	    appUserRepository.deleteById(id);
	}

	public List<AppUserResponseDTO> getUnapprovedUsers() {
		List<AppUser> users = appUserRepository.findByApprovedFalse();

		if (users == null) {
			throw new CustomAppException("User data is not available right now.");
		}

		return users.stream().map(mapper::toDto).collect(Collectors.toList());
	}
	public List<AppUserResponseDTO> getAllAgents() {
	    return appUserRepository.findByRoleIgnoreCase("AGENT").stream()
	            .map(user -> new AppUserResponseDTO(
	                    user.getId(),
	                    user.getUsername(),
	                    user.getRole(),
	                    user.isApproved()
	            )).collect(Collectors.toList());
	}



}
