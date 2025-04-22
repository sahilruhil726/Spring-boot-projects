package com.propertyapp.property.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;

import com.propertyapp.property.entity.Service;
import com.propertyapp.property.rep.ServiceRepository;

import java.util.List;
import java.util.Optional;

@org.springframework.stereotype.Service
public class ServiceService {

    @Autowired
    private ServiceRepository serviceRepository;

    // ✅ Add a new service
    public Service addService(Service service) {
        return serviceRepository.save(service);
    }

    // ✅ Get all services
    public List<Service> getAllServices() {
        return serviceRepository.findAll();
    }

    // ✅ Get service by ID
    public Optional<Service> getServiceById(String id) {
        return serviceRepository.findById(id);
    }

    // ✅ Update service
    public Service updateService(String id, Service updatedService) {
        if (serviceRepository.existsById(id)) {
            updatedService.setId(id); // Ensure ID is set
            return serviceRepository.save(updatedService);
        } else {
            throw new RuntimeException("Service not found with ID: " + id);
        }
    }

    // ✅ Delete service
    public boolean deleteServiceById(String serviceId) {
        Optional<Service> serviceOpt = serviceRepository.findById(serviceId);
        if (serviceOpt.isEmpty()) {
            return false;
        }

        serviceRepository.deleteById(serviceId);
        return true;
    }

    public List<Service> getServicesByUserId(String userId) {
        return serviceRepository.findByUserId(userId);
    }


}

