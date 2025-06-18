package com.propertyapp.property.rep;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.propertyapp.property.entity.AdminUploadProperties;

public interface AdminUploadPropertiesRepo extends MongoRepository<AdminUploadProperties, String> {
	
	 List<AdminUploadProperties> findByAgentId(String agentId);

}
