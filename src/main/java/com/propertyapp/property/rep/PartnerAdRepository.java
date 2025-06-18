package com.propertyapp.property.rep;
import com.propertyapp.property.entity.PartnerAd;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface PartnerAdRepository extends MongoRepository<PartnerAd, String> {
    List<PartnerAd> findByApprovedByAdminTrue();
}