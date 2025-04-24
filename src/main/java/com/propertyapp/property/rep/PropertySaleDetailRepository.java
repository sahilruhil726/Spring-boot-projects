package com.propertyapp.property.rep;

import com.propertyapp.property.entity.PropertySaleDetail;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PropertySaleDetailRepository extends MongoRepository<PropertySaleDetail, String> {
	long countByUserId(String userId);
}
