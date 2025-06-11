package com.propertyapp.property.rep;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import com.propertyapp.property.entity.AppUser;

public interface AppUserRepository extends MongoRepository<AppUser, String> {
	Optional<AppUser> findByUsername(String username); // Corrected method

	// Optional<AppUser> findByRoleIgnoreCase(String role);
	@Query("{ 'role' : { $regex: ?0, $options: 'i' } }")
	List<AppUser> findByRoleIgnoreCase(String role);

	List<AppUser> findByApprovedFalse();

	
	List<AppUser> findByRole(String role);

}
