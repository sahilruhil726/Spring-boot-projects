package com.propertyapp.property.service;




import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.propertyapp.property.entity.AgentProfile;
import com.propertyapp.property.rep.AgentProfileRepository;

import java.util.Optional;

@Service
public class AgentProfileService {

    @Autowired
    private AgentProfileRepository agentProfileRepository;

    // Create a new agent profile
    public AgentProfile createProfile(AgentProfile profile) {
        return agentProfileRepository.save(profile);
    }

    // Update an existing agent profile
    public AgentProfile updateProfile(String id, AgentProfile updatedProfile) {
        Optional<AgentProfile> existingProfileOpt = agentProfileRepository.findById(id);

        if (existingProfileOpt.isPresent()) {
            AgentProfile existingProfile = existingProfileOpt.get();
            existingProfile.setName(updatedProfile.getName());
            existingProfile.setContactInfo(updatedProfile.getContactInfo());
            existingProfile.setService(updatedProfile.getService()); // Set the updated service
            return agentProfileRepository.save(existingProfile);
        } else {
            throw new RuntimeException("Agent Profile with ID " + id + " not found.");
        }
    }
}
