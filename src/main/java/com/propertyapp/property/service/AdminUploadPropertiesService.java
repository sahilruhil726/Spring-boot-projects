package com.propertyapp.property.service;

import java.util.List;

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
		AdminUploadProperties properties = AdminUploadPropertiesMapper.toEntity(admindto);
		AdminUploadProperties saved = repo.save(properties);
		return AdminUploadPropertiesMapper.toDto(saved);
		
		
		
	}
	public List<AdminUploadProperties> getPropertiesByAgentId(String agentId) {
        return repo.findByAgentId(agentId);
    }
}
