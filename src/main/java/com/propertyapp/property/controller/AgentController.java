package com.propertyapp.property.controller;



import com.propertyapp.property.entity.Agent;
import com.propertyapp.property.service.AgentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/agents")
public class AgentController {

    @Autowired
    private AgentService agentService;

    /**
     * Endpoint to update an agent's profile.
     *
     * @param agentId the ID of the agent to update
     * @param updatedAgent the updated agent details
     * @return the updated agent
     */
    @PutMapping("/{id}/update")
    public ResponseEntity<Agent> updateProfile(@PathVariable("id") String agentId, @RequestBody Agent updatedAgent) {
        Agent updatedProfile = agentService.updateProfile(agentId, updatedAgent);
        return ResponseEntity.ok(updatedProfile);
    }

    /**
     * Endpoint to apply for a new service.
     *
     * @param agentId the ID of the agent applying for the service
     * @param serviceName the name of the service to apply for
     * @return the updated agent with applied services
     */
    @PostMapping("/{id}/apply")
    public ResponseEntity<Agent> applyForService(@PathVariable("id") String agentId, @RequestParam("service") String serviceName) {
        Agent updatedAgent = agentService.applyForService(agentId, serviceName);
        return ResponseEntity.ok(updatedAgent);
    }
}
