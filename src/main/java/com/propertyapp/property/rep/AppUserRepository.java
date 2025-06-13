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
	
	 Optional<AppUser> findByReferralCode(String referralCode);
	    boolean existsByReferralCode(String referralCode);
	    
	    @Query(value = "{'referredBy.$id': ?0}", fields = "{'name': 1, 'email': 1}")
	    List<AppUser> findReferralsByUserId(String userId);


	
	List<AppUser> findByRole(String role);

}
