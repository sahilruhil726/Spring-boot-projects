package com.propertyapp.property.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.propertyapp.property.entity.User;
import com.propertyapp.property.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    
    @PutMapping("/{id}/profile")
    public User saveOrUpdateUserProfile(@PathVariable String id,@Valid @RequestBody User userDetails) {
        return userService.saveOrUpdateUserProfile(id, userDetails);
    }

   
    
}

