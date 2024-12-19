package com.propertyapp.property.rep;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.propertyapp.property.entity.AppUser;

public interface AppUserRepository extends MongoRepository<AppUser, String> {
    Optional<AppUser> findByUsername(String username); // Corrected method
}


