package com.propertyapp.property.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.propertyapp.property.dto.AdminUploadPropertiesDto;
import com.propertyapp.property.entity.AdminUploadProperties;
import com.propertyapp.property.mapper.AdminUploadPropertiesMapper;
import com.propertyapp.property.rep.AdminUploadPropertiesRepo;
@Service
public class AdminUploadPropertiesService {
	@Autowired
	private AdminUploadPropertiesRepo repo;
	
public AdminUploadPropertiesDto addproperty(AdminUploadPropertiesDto admindto) {
 
	    
	    Optional<AdminUploadProperties> existing = repo.findByOwnernameAndOwnerNumber(
	        admindto.getOwnername(), admindto.getOwnerNumber());
 
	    if (existing.isPresent()) {
	        throw new RuntimeException("Property with same owner name and number already exists");
	    }
 
	   
	    AdminUploadProperties properties = AdminUploadPropertiesMapper.toEntity(admindto);
	    AdminUploadProperties saved = repo.save(properties);
	    return AdminUploadPropertiesMapper.toDto(saved);
	}
	public List<AdminUploadProperties> getPropertiesByAgentId(String agentId) {
        return repo.findByAgentId(agentId);
    }
	
	public List<AdminUploadPropertiesDto> getAllProperties() {
	    List<AdminUploadProperties> propertyList = repo.findAll();
	    return propertyList.stream()
	            .map(AdminUploadPropertiesMapper::toDto)
	            .collect(Collectors.toList());
	}
}
