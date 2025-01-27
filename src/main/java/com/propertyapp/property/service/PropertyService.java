package com.propertyapp.property.service;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.propertyapp.dto.PropertyUploadRequest;
import com.propertyapp.property.entity.Property;
import com.propertyapp.property.rep.AgentProfileRepository;
import com.propertyapp.property.rep.PropertyRepository;

@Service
public class PropertyService {

    @Autowired
    private PropertyRepository propertyRepository;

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
    public void uploadProperty(PropertyUploadRequest request) {
    	
    	 // Custom Validation: Ensure at least one image is provided
        if (request.getImages().length == 0) {
            throw new IllegalArgumentException("At least one image is required.");
        }
        
        Property property = new Property();
        property.setCity(request.getCity());
        property.setArea(request.getArea());
        property.setSector(request.getSector());
        property.setAddress(request.getAddress());
        property.setDescription(request.getDescription());
        property.setImages(request.getImages());
        property.setAgentContact(request.getAgentContact());
        property.setAgentId(request.getAgentId());

        
        propertyRepository.save(property);
    }
}
