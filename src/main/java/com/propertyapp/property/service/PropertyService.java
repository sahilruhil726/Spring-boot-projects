package com.propertyapp.property.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.propertyapp.property.entity.Property;
import com.propertyapp.property.entity.PropertyUploadRequest;
import com.propertyapp.property.rep.PropertyRepository;
import java.util.List;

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

    public Property uploadProperty(PropertyUploadRequest request, String userId) {
        if (request.getMediaUrls().length == 0) {
            throw new IllegalArgumentException("At least one image or video is required.");
        }

        Property property = new Property();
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
        property.setUserId(userId);


        return propertyRepository.save(property);
    }
    
    public Property getPropertyById(String propertyId) {
        return propertyRepository.findById(propertyId)
                .orElseThrow(() -> new RuntimeException("Property not found with ID: " + propertyId));
    }
    public List<Property> getPropertiesByUserId(String userId) {
        return propertyRepository.findByUserId(userId);
    }

}
