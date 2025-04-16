package com.propertyapp.property.mapper;

import org.springframework.stereotype.Component;

import com.propertyapp.property.dto.AppUserResponseDTO;
import com.propertyapp.property.entity.AppUser;

@Component
public class AppUserMapper {

	public AppUserResponseDTO toDto(AppUser user) {
		AppUserResponseDTO dto = new AppUserResponseDTO();
		dto.setId(user.getId());
		dto.setUsername(user.getUsername());
		dto.setRole(user.getRole());
		dto.setApproved(user.isApproved());
		return dto;
	}
}
