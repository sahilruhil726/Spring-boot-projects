package com.propertyapp.property.rep;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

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

    @Query("{ '_id': ?0 }")
    Optional<Property> findByCustomId(ObjectId id);

    Optional<Property> findByPropertyName(String propertyName);
    

}

