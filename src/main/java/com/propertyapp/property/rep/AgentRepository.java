package com.propertyapp.property.rep;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.propertyapp.property.entity.Agent;

public interface AgentRepository extends MongoRepository<Agent, String> {
    Optional<Agent> findById(String id);
}

