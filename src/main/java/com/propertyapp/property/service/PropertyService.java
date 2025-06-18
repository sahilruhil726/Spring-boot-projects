package com.propertyapp.property.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.propertyapp.property.dto.AgentPropertyStatsDTO;
import com.propertyapp.property.dto.PropertyViewInfoDTO;
import com.propertyapp.property.dto.PropertyWithStatusDTO;
import com.propertyapp.property.entity.AppUser;
import com.propertyapp.property.entity.Property;
import com.propertyapp.property.entity.PropertySaleDetail;
import com.propertyapp.property.entity.PropertyUploadRequest;
import com.propertyapp.property.entity.UserPropertyStatsResponse;
import com.propertyapp.property.rep.AppUserRepository;
import com.propertyapp.property.rep.PropertyRepository;
import com.propertyapp.property.rep.PropertySaleDetailRepository;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class PropertyService {

	@Autowired
	private PropertyRepository propertyRepository;

	@Autowired
	private AppUserRepository appUserRepository;

	@Autowired
	private PropertySaleDetailRepository saleRepository;

	public List<Property> searchProperties(String city, String area, String sector) {
		city = city != null ? city.trim() : null;
		area = area != null ? area.trim() : null;
		sector = sector != null ? sector.trim() : null;

		if (sector != null && !sector.isEmpty()) {
			return propertyRepository.findByCityAndAreaAndSector(city, area, sector);
		} else if (area != null && !area.isEmpty()) {
			return propertyRepository.findByCityAndArea(city, area);
		} else {
			return propertyRepository.findByCity(city);
		}
	}

	public Property uploadProperty(PropertyUploadRequest request, String userId) {
		if (request.getMediaUrls().length == 0) {
			throw new IllegalArgumentException("At least one image or video is required.");
		}
		AppUser user = appUserRepository.findById(userId).orElseThrow(()->new RuntimeException("user not found"));
		if(user == null) {
			throw new RuntimeException("user not found ");
			}else {
		Property property = new Property();
		property.setPropertyName(request.getPropertyName());
		property.setOption(request.getOption());
		property.setMediaUrls(request.getMediaUrls());
		property.setPropertyType(request.getPropertyType());
		property.setAmount(request.getAmount());
		property.setDescription(request.getDescription());
		property.setCity(request.getCity());
		property.setArea(request.getArea());
		property.setSector(request.getSector());
		property.setAddress(request.getAddress());
		property.setAgentName(request.getAgentName());
		property.setAgentMobile(request.getAgentMobile());
		property.setUserId(userId);
		property.setSubscribe(user.isSubscribed());

		return propertyRepository.save(property);
	}
	}

	public Property getPropertyById(String propertyId) {
		return propertyRepository.findById(propertyId)
				.orElseThrow(() -> new RuntimeException("Property not found with ID: " + propertyId));
	}


	
	public List<PropertyWithStatusDTO> getPropertiesByUserId(String userId) {
	    List<Property> properties = propertyRepository.findByUserId(userId);

	    return properties.stream().map(property -> {
//	        boolean isSold = property.getPropertySaleDetails() != null &&
//	                         property.getPropertySaleDetails().stream().anyMatch(PropertySaleDetail::isSold);
	    	 boolean isSold = property.isSold() && property.getPropertySaleDetails().stream().anyMatch(PropertySaleDetail::isSold);;
	        String soldStatusMessage = isSold ? "This property is sold" : "This property is not sold yet";

	        return new PropertyWithStatusDTO(
	                property.getId(),
	                property.getPropertyName(),
	                property.getMediaUrls(), 
	                property.getPropertyType(),
	                property.getAmount(),
	                property.getDescription(),
	                property.getCity(),
	                property.getArea(),
	                property.getSector(),
	                property.getAddress(),
	                property.getAgentName(),
	                property.getAgentMobile(),
	                property.getUserId(), 
	                isSold,                
	                property.getViewedByUsers(), 
	                property.getPropertySaleDetails(), 
	                soldStatusMessage     
	        );
	    }).collect(Collectors.toList());
	}



	public boolean deletePropertyById(String propertyId) {
		Optional<Property> propertyOpt = propertyRepository.findById(propertyId);
		if (propertyOpt.isPresent()) {
			propertyRepository.deleteById(propertyId);
			return true;
		}
		return false;
	}

	public Property updatePropertyByAdmin(String propertyId, PropertyUploadRequest request) {
		Optional<Property> existingOpt = propertyRepository.findById(propertyId);
		if (!existingOpt.isPresent()) {
			throw new NoSuchElementException("Property not found with ID: " + propertyId);
		}

		Property property = existingOpt.get();
		property.setPropertyName(request.getPropertyName());
		property.setMediaUrls(request.getMediaUrls());
		property.setPropertyType(request.getPropertyType());
		property.setAmount(request.getAmount());
		property.setDescription(request.getDescription());
		property.setCity(request.getCity());
		property.setArea(request.getArea());
		property.setSector(request.getSector());
		property.setAddress(request.getAddress());
		property.setAgentName(request.getAgentName());
		property.setAgentMobile(request.getAgentMobile());

		return propertyRepository.save(property); // Return updated property
	}

	public Property getPropertyByIdAndTrackView(String propertyId, String userId) {
		Property property = propertyRepository.findById(propertyId)
				.orElseThrow(() -> new RuntimeException("Property not found with id: " + propertyId));

		if (property.getViewedByUsers() == null) {
			property.setViewedByUsers(new HashSet<>());
		}

		// Only add if not already viewed
		if (!property.getViewedByUsers().contains(userId)) {
			property.getViewedByUsers().add(userId);
			propertyRepository.save(property); // Save the update
		}

		return property;
	}
	public UserPropertyStatsResponse getUserPropertyStats(String userId) {
        Optional<AppUser> userOpt = appUserRepository.findById(userId);
        if (userOpt.empty() != null) {
            throw new RuntimeException("User not found");
        }

        AppUser user = userOpt.get();

        // Count how many properties the user uploaded
        long propertyUploadCount = propertyRepository.countByUserId(userId);

        // Fetch all properties uploaded by user
        List<Property> properties = propertyRepository.findByUserId(userId);

        // Count unique views (add all userIds from each property's viewedByUsers set)
        Set<String> totalViewers = new HashSet<>();
        for (Property property : properties) {
            if (property.getViewedByUsers() != null) {
                totalViewers.addAll(property.getViewedByUsers());
            }
        }

        long totalViewsCount = totalViewers.size();
        long finalizedSalesCount = saleRepository.countByUserId(userId);


        return new UserPropertyStatsResponse(user.getUsername(), propertyUploadCount, totalViewsCount,finalizedSalesCount);
    }
	


	public List<UserPropertyStatsResponse> getAllAgentPropertyStats() {
		List<AppUser> agents = appUserRepository.findByRoleIgnoreCase("AGENT");

		List<UserPropertyStatsResponse> statsList = new ArrayList<>();

		for (AppUser agent : agents) {
			String agentId = agent.getId();

			long propertyUploadCount = propertyRepository.countByUserId(agentId);

			List<Property> properties = propertyRepository.findByUserId(agentId);

			Set<String> totalViewers = new HashSet<>();
			for (Property property : properties) {
				if (property.getViewedByUsers() != null) {
					totalViewers.addAll(property.getViewedByUsers());
				}
			}

			long totalViewsCount = totalViewers.size();

			long finalizedSalesCount = saleRepository.countByUserId(agentId);

			UserPropertyStatsResponse response = new UserPropertyStatsResponse(agent.getUsername(), propertyUploadCount,
					totalViewsCount, finalizedSalesCount);

			statsList.add(response);
		}

		return statsList;
	}

	public boolean finalizeSale(String propertyId, String currentUserId) {

		Optional<Property> optionalProperty = propertyRepository.findById(propertyId);

		if (!optionalProperty.isPresent()) {
			System.out.println("Property not found with id: " + propertyId);
			return false;
		}

		Property property = optionalProperty.get();

		if (!isAuthorizedToFinalizeSale(property, currentUserId)) {
			return false;
		}

		property.setSold(true);
		propertyRepository.save(property);
		return true;
	}

	private boolean isAuthorizedToFinalizeSale(Property property, String currentUserId) {
		if (property.getUserId().equals(currentUserId)) {
			return true;
		}

		return isAdmin(currentUserId);
	}

	private boolean isAdmin(String userId) {
		return appUserRepository.findById(userId).map(user -> user.getRole().contains("ADMIN")).orElse(false);
	}
	 public AgentPropertyStatsDTO getAgentPropertyStats(String agentId) {
	        AppUser agent = appUserRepository.findById(agentId)
	        		.orElseThrow(() -> new RuntimeException("User not found"));

	        List<Property> properties = propertyRepository.findByUserId(agentId);

	        List<PropertyViewInfoDTO> propertyDTOs = properties.stream().map(property -> {
	            PropertyViewInfoDTO dto = new PropertyViewInfoDTO();
	            dto.setPropertyId(property.getId());
	            dto.setPropertyName(property.getPropertyName());
	            dto.setDescription(property.getDescription());
	            dto.setAmount(property.getAmount());
	            dto.setViewCount(
	                property.getViewedByUsers() != null ? property.getViewedByUsers().size() : 0
	            );
	            return dto;
	        }).collect(Collectors.toList());

	        AgentPropertyStatsDTO response = new AgentPropertyStatsDTO();
	        response.setUsername(agent.getUsername());
	        response.setProperties(propertyDTOs);

	        return response;
	    }


}
