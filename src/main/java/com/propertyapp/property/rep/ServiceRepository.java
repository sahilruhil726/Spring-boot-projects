package com.propertyapp.property.rep;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.propertyapp.property.entity.Service;

@Repository
public interface ServiceRepository extends MongoRepository<Service, String> {
	List<Service> findByUserId(String userId);

}
