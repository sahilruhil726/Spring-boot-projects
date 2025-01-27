package com.propertyapp.property.rep;




import org.springframework.data.mongodb.repository.MongoRepository;

import com.propertyapp.property.entity.Vendor;

import java.util.List;

public interface VendorRepository extends MongoRepository<Vendor, String> {
    List<Vendor> findByServicesContaining(String serviceName);
    List<Vendor> findByAvailability(String availability);
}

