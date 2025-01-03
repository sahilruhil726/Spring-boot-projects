package com.propertyapp.property.service;





import com.propertyapp.property.entity.VendorService; // Your entity class

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.propertyapp.property.rep.ServiceRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ServiceManager {

    @Autowired
    private ServiceRepository serviceRepository;

    // Add a new service
    public VendorService addService(VendorService service) {
        return serviceRepository.save(service);
    }

    // Edit an existing service
    public VendorService editService(String id, VendorService updatedService) {
        Optional<VendorService> existingService = serviceRepository.findById(id);

        if (existingService.isPresent()) {
            VendorService service = existingService.get();
            service.setServiceName(updatedService.getServiceName());
            service.setDescription(updatedService.getDescription());
            service.setPricing(updatedService.getPricing());
            return serviceRepository.save(service);
        } else {
            throw new RuntimeException("Service with ID " + id + " not found.");
        }
    }

    // Get all services for an agent
    public List<VendorService> getServicesByAgentId(String agentId) {
        return serviceRepository.findByAgentId(agentId);
    }
}
