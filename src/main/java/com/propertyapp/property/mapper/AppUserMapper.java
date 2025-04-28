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
		dto.setMobilenumber(user.getMobilenumber());
		dto.setServiceType(user.getServiceType());
		dto.setApprovedByAdminId(user.getApprovedByAdminId());
		dto.setCreatedByAdminId(user.getCreatedByAdminId());
		dto.setReferralLink(user.getReferralLink());
		dto.setEmail(user.getEmail());
		dto.setReferredBy(user.getReferredBy());
		dto.setTotalEarnings(user.getTotalEarnings());
		return dto;
	}
}
