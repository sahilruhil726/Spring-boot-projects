package com.propertyapp.property.dto;

import java.util.List;

public class AgentPropertyStatsDTO {
	
	private String username;
    private List<PropertyViewInfoDTO> properties;
    
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public List<PropertyViewInfoDTO> getProperties() {
		return properties;
	}
	public void setProperties(List<PropertyViewInfoDTO> properties) {
		this.properties = properties;
	}

}
