package com.propertyapp.property.rep;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.propertyapp.property.entity.Property;

import java.util.List;
import java.util.Optional;

public interface PropertyRepository extends MongoRepository<Property, String> {

    List<Property> findByCityAndAreaAndSector(String city, String area, String sector);

    List<Property> findByCityAndArea(String city, String area);

    List<Property> findByCity(String city);
    
    Optional<Property> findById(String id);
    
    List<Property> findByUserId(String userId);

    
    long countByUserId(String userId);


    Optional<Property> findByPropertyName(String propertyName);

}

