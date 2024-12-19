package com.propertyapp.property.rep;







import org.springframework.data.mongodb.repository.MongoRepository;

import com.propertyapp.property.entity.User;


public interface UserRepository extends MongoRepository<User, String> {
    
}


