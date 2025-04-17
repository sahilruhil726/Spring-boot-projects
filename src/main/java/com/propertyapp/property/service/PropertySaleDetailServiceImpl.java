package com.propertyapp.property.service;

import com.propertyapp.property.dto.PropertySaleDetailDTO;
import com.propertyapp.property.entity.AppUser;
import com.propertyapp.property.entity.Property;
import com.propertyapp.property.entity.PropertySaleDetail;
import com.propertyapp.property.mapper.PropertySaleDetailMapper;
import com.propertyapp.property.rep.AppUserRepository;
import com.propertyapp.property.rep.PropertyRepository;
import com.propertyapp.property.rep.PropertySaleDetailRepository;
import com.propertyapp.property.serviceinterfc.PropertySaleDetailService;
import com.propertyapp.utility.JwtUtil;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PropertySaleDetailServiceImpl implements PropertySaleDetailService {

	@Autowired
	private JwtUtil jwtUtil;

	@Autowired
	private PropertySaleDetailRepository repository;
	@Autowired
	PropertyRepository propertyRepository;

	@Autowired
	private PropertySaleDetailMapper mapper;

	@Autowired
	private AppUserRepository appUserRepository; // Inject the AppUser repo

	@Autowired
	private HttpServletRequest request;

	public String getLoggedInUsernameFromToken() {
		String authHeader = request.getHeader("Authorization");

		if (authHeader != null && authHeader.startsWith("Bearer ")) {
			String token = authHeader.substring(7);
			return jwtUtil.extractUsername(token);
		} else {
			throw new RuntimeException("JWT Token is missing");
		}
	}

	@Override
	public PropertySaleDetailDTO createSaleDetail(PropertySaleDetailDTO dto) {
		String username = getLoggedInUsernameFromToken();

		AppUser user = appUserRepository.findByUsername(username)
				.orElseThrow(() -> new RuntimeException("AppUser not found"));

		Property property = propertyRepository.findByPropertyName(dto.getPropertyName()).orElseThrow(
				() -> new RuntimeException("Property with name '" + dto.getPropertyName() + "' not found"));

		PropertySaleDetail entity = mapper.toEntity(dto);
		entity.setUserId(user.getId());
		entity.setProperty(property);

		PropertySaleDetail saved = repository.save(entity);

		if (user.getPropertySaleDetails() == null) {
			user.setPropertySaleDetails(new ArrayList<>());
		}
		user.getPropertySaleDetails().add(saved.getId());
		appUserRepository.save(user);

		PropertySaleDetail fetched = repository.findById(saved.getId())
				.orElseThrow(() -> new RuntimeException("Failed to reload saved entity"));
		Property fullProperty = propertyRepository.findById(fetched.getProperty().getId())
				.orElseThrow(() -> new RuntimeException("Property not found while fetching for DTO mapping"));
		fetched.setProperty(fullProperty);

		return mapper.toDTO(fetched);
	}

	@Override
	public PropertySaleDetailDTO getSaleDetailById(String id) {
		PropertySaleDetail entity = repository.findById(id)
				.orElseThrow(() -> new RuntimeException("Sale detail not found with id: " + id));
		return mapper.toDTO(entity);
	}

	@Override
	public List<PropertySaleDetailDTO> getAllSaleDetails() {
		return mapper.toDTOList(repository.findAll());
	}

	@Override
	public PropertySaleDetailDTO updateSaleDetail(String id, PropertySaleDetailDTO dto) {
		PropertySaleDetail existing = repository.findById(id)
				.orElseThrow(() -> new RuntimeException("Sale detail not found with id: " + id));

		existing.setUsername(dto.getUsername());
		existing.setContactNumber(dto.getContactNumber());
		existing.setEmail(dto.getEmail());
		existing.setSalePrice(dto.getSalePrice());
		existing.setSaleDate(dto.getSaleDate());

		return mapper.toDTO(repository.save(existing));
	}

	@Override
	public void deleteSaleDetail(String id) {
		repository.deleteById(id);
	}
}
