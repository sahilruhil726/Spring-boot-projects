package com.propertyapp.property.rep;



import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;


import com.propertyapp.property.entity.AgentProfile;

public interface AgentProfileRepository extends MongoRepository<AgentProfile, String> {
    Optional<AgentProfile> findById(String id);
}

