package com.propertyapp.property.service;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.propertyapp.property.entity.AppUser;
import com.propertyapp.property.rep.AppUserRepository;
@Service
public class SubscriptionService {
	
	@Autowired
	private AppUserRepository appuserrepo;
	
	public String subscribeAgent(String userId) {
		AppUser user = appuserrepo.findById(userId).orElseThrow(()->new RuntimeException("user not found"));
		
		if(!"AGENT".equals(user.getRole())) {
			throw new RuntimeException("Only agent can subscribe");
		}
		user.setSubscribed(true);
		user.setSubscriptionStartDate(LocalDate.now());
		user.setSubscriptionEndDate(LocalDate.now().plusMonths(1));
		appuserrepo.save(user);
		return "agent subscribed sucessfully";
		
	}

}
