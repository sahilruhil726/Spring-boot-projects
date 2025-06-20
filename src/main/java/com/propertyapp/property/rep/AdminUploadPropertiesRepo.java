package com.propertyapp.property.rep;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.propertyapp.property.entity.AdminUploadProperties;

public interface AdminUploadPropertiesRepo extends MongoRepository<AdminUploadProperties, String> {
	
	 List<AdminUploadProperties> findByAgentId(String agentId);

	Optional<AdminUploadProperties> findByOwnernameAndOwnerNumber(String ownername, String ownerNumber);

}
