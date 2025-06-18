package com.propertyapp.property.service;

import com.propertyapp.property.dto.PartnerAdDTO;
import com.propertyapp.property.entity.AppUser;
import com.propertyapp.property.entity.PartnerAd;
import com.propertyapp.property.mapper.PartnerAdMapper;
import com.propertyapp.property.rep.AppUserRepository;
import com.propertyapp.property.rep.PartnerAdRepository;
import com.propertyapp.property.serviceinterfc.PartnerAdService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PartnerAdServiceImpl implements PartnerAdService {

	@Autowired
	private PartnerAdRepository adRepository;

	@Autowired
	private AppUserRepository appUserRepository;

	@Override
	public PartnerAdDTO createAd(PartnerAdDTO adDTO) {
		String username = SecurityContextHolder.getContext().getAuthentication().getName();

		Optional<AppUser> userOpt = appUserRepository.findByUsername(username);
		if (!userOpt.isPresent()) {
			throw new UsernameNotFoundException("User not found: " + username);
		}

		AppUser user = userOpt.get();

		PartnerAd ad = PartnerAdMapper.toEntity(adDTO);

		if (user.getRole().contains("ADMIN")) {
			ad.setApprovedByAdmin(true);
		} else {
			ad.setApprovedByAdmin(false);
		}

		ad.setCreatedAt(LocalDateTime.now());

		return PartnerAdMapper.toDTO(adRepository.save(ad));
	}

	@Override
	public List<PartnerAdDTO> getAllAds() {
		return adRepository.findAll().stream().map(PartnerAdMapper::toDTO).collect(Collectors.toList());
	}

	@Override
	public List<PartnerAdDTO> getApprovedAds() {
		return adRepository.findByApprovedByAdminTrue().stream().map(PartnerAdMapper::toDTO)
				.collect(Collectors.toList());
	}

	@Override
	public PartnerAdDTO updateAd(String id, PartnerAdDTO adDTO) {
		Optional<PartnerAd> existing = adRepository.findById(id);
		if (!existing.isPresent()) {
			throw new RuntimeException("Ad not found");
		}
		PartnerAd ad = existing.get();
		ad.setTitle(adDTO.getTitle());
		ad.setDescription(adDTO.getDescription());
		ad.setImageUrl(adDTO.getImageUrl());
		ad.setPartnerName(adDTO.getPartnerName());
		ad.setApprovedByAdmin(adDTO.isApprovedByAdmin());
		return PartnerAdMapper.toDTO(adRepository.save(ad));
	}

	@Override
	public void deleteAd(String id) {
		adRepository.deleteById(id);
	}
}
