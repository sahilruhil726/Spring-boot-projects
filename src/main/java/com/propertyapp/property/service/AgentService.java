package com.propertyapp.property.service;



import com.propertyapp.property.entity.Agent;
import com.propertyapp.property.rep.AgentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AgentService {

    @Autowired
    private AgentRepository agentRepository;

   
    public Agent updateProfile(String agentId, Agent updatedAgent) {
        Optional<Agent> existingAgentOpt = agentRepository.findById(agentId);
        if (existingAgentOpt.isEmpty()) {
            throw new RuntimeException("Agent with ID " + agentId + " not found.");
        }

        Agent existingAgent = existingAgentOpt.get();
        existingAgent.setName(updatedAgent.getName());
        existingAgent.setContactInfo(updatedAgent.getContactInfo());
        existingAgent.setSkills(updatedAgent.getSkills());

        return agentRepository.save(existingAgent);
    }

   
    public Agent applyForService(String agentId, String serviceName) {
        Optional<Agent> existingAgentOpt = agentRepository.findById(agentId);
        if (existingAgentOpt.isEmpty()) {
            throw new RuntimeException("Agent with ID " + agentId + " not found.");
        }

        Agent existingAgent = existingAgentOpt.get();

       
        if (!existingAgent.getAppliedServices().contains(serviceName)) {
            existingAgent.getAppliedServices().add(serviceName);
        }

        return agentRepository.save(existingAgent);
    }
}
