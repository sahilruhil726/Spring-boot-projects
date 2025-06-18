package com.propertyapp.property.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.propertyapp.property.entity.AdminUploadProperties;
import com.propertyapp.property.service.AdminUploadPropertiesService;

@RestController
@RequestMapping("/api/properties")
public class AgentController {
	 @Autowired
	 private AdminUploadPropertiesService propertiesService;
	 
	 @GetMapping("/by-agent/{agentId}")
	    public List<AdminUploadProperties> getPropertiesByAgent(@PathVariable String agentId) {
	        return propertiesService.getPropertiesByAgentId(agentId);
	    }

}
