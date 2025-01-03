package com.propertyapp.property.rep;



import org.springframework.data.mongodb.repository.MongoRepository;

import com.propertyapp.property.entity.VendorService;

import java.util.List;

public interface ServiceRepository extends MongoRepository<VendorService, String> {
    List<VendorService> findByAgentId(String agentId); // Custom query method
}





