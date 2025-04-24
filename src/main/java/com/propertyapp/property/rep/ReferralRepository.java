package com.propertyapp.property.rep;

import com.propertyapp.property.entity.Referral;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface ReferralRepository extends MongoRepository<Referral, String> {
    List<Referral> findByReferrerId(String referrerId);
    Referral findByReferralLink(String referralLink);
    int countByReferrerId(String referrerId);
}
