package com.propertyapp.property.mapper;

import com.propertyapp.property.dto.PartnerAdDTO;
import com.propertyapp.property.entity.PartnerAd;

public class PartnerAdMapper {
	public static PartnerAd toEntity(PartnerAdDTO dto) {
		PartnerAd ad = new PartnerAd();
		ad.setId(dto.getId());
		ad.setTitle(dto.getTitle());
		ad.setDescription(dto.getDescription());
		ad.setImageUrl(dto.getImageUrl());
		ad.setPartnerName(dto.getPartnerName());
		ad.setApprovedByAdmin(dto.isApprovedByAdmin());
		return ad;
	}

	public static PartnerAdDTO toDTO(PartnerAd ad) {
		PartnerAdDTO dto = new PartnerAdDTO();
		dto.setId(ad.getId());
		dto.setTitle(ad.getTitle());
		dto.setDescription(ad.getDescription());
		dto.setImageUrl(ad.getImageUrl());
		dto.setPartnerName(ad.getPartnerName());
		dto.setApprovedByAdmin(ad.isApprovedByAdmin());
		return dto;
	}
}
