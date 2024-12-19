package com.propertyapp.property.service;




import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.propertyapp.property.entity.User;
import com.propertyapp.property.exception.UserNotFoundException;
import com.propertyapp.property.rep.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User saveOrUpdateUserProfile(String id, User user) {
       
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User with ID " + id + " not found"));

       
        existingUser.setName(user.getName());
        existingUser.setEmail(user.getEmail());
        existingUser.setRole(user.getRole());

       
        return userRepository.save(existingUser);
    }
}
