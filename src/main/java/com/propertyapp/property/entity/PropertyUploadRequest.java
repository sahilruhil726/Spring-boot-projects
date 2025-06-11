package com.propertyapp.property.entity;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.propertyapp.property.ennum.PropertyOption;

public class PropertyUploadRequest {

    @NotBlank(message = "Property name is required")
    private String propertyName;

    @NotEmpty(message = "At least one image or video is required")
    private String[] mediaUrls;

    @NotBlank(message = "Property type is required")
    private String propertyType;

    @NotNull(message = "Amount is required")
    private Double amount;

    @NotBlank(message = "Property description is required")
    private String description;

    @NotBlank(message = "City is required")
    private String city;

    @NotBlank(message = "Area is required")
    private String area;

    @NotBlank(message = "Sector is required")
    private String sector;

    @NotBlank(message = "Address is required")
    private String address;

    @NotBlank(message = "Agent name is required")
    private String agentName;

    @NotBlank(message = "Agent mobile number is required")
    private String agentMobile;
    
    @NotNull
    private PropertyOption option;

    

    public PropertyOption getOption() {
		return option;
	}
	public void setOption(PropertyOption option) {
		this.option = option;
	}
	public String getPropertyName() { return propertyName; }
    public void setPropertyName(String propertyName) { this.propertyName = propertyName; }

    public String[] getMediaUrls() { return mediaUrls; }
    public void setMediaUrls(String[] mediaUrls) { this.mediaUrls = mediaUrls; }

    public String getPropertyType() { return propertyType; }
    public void setPropertyType(String propertyType) { this.propertyType = propertyType; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getArea() { return area; }
    public void setArea(String area) { this.area = area; }

    public String getSector() { return sector; }
    public void setSector(String sector) { this.sector = sector; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getAgentName() { return agentName; }
    public void setAgentName(String agentName) { this.agentName = agentName; }

    public String getAgentMobile() { return agentMobile; }
    public void setAgentMobile(String agentMobile) { this.agentMobile = agentMobile; }
}
