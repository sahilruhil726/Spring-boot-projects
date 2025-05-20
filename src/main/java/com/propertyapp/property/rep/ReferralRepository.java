package com.propertyapp.property.rep;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import com.propertyapp.property.entity.AppUser;
import com.propertyapp.property.entity.Referral;
@Repository
public interface ReferralRepository extends MongoRepository<Referral, String> {
	@Query("{ 'referee': ?0, 'used': ?1 }")
	boolean existsByRefereeAndUsedCustom(AppUser referee, boolean used);
    
    Optional<Referral> findByReferrerAndReferee(AppUser referrer, AppUser referee);
    
    List<Referral> findByReferee(AppUser referee);

    
    List<Referral> findByReferrerAndUsedTrue(AppUser referrer);
}
