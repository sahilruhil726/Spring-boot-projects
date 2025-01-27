package com.propertyapp.property.entity;




import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Document(collection = "services")
public class VendorService {
    @Id
    private String id;
    
    @NotBlank(message = "Service name is required.")
    @Size(max = 100, message = "Service name cannot exceed 100 characters.")
    private String serviceName;
    
    @NotBlank(message = "Description is required.")
    @Size(max = 500, message = "Description cannot exceed 500 characters.")
    private String description;
    
    @NotNull(message = "Pricing is required.")
    @Min(value = 0, message = "Pricing must be a positive value.")
    private Double pricing;
    
    @NotBlank(message = "Agent ID is required.")
    private String agentId; // Link service to an agent

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getPricing() {
        return pricing;
    }

    public void setPricing(Double pricing) {
        this.pricing = pricing;
    }

    public String getAgentId() {
        return agentId;
    }

    public void setAgentId(String agentId) {
        this.agentId = agentId;
    }
}
