package com.propertyapp.property.entity;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

public class PropertyUploadRequest {

    @NotBlank(message = "City is required")
    private String city;

    @NotBlank(message = "Area is required")
    private String area;

    @NotBlank(message = "Sector is required")
    private String sector;

    @NotBlank(message = "Address is required")
    private String address;

    private String description;

    @NotEmpty(message = "At least one image is required")
    private String[] images;

    @NotBlank(message = "Agent contact is required")
    private String agentContact;

    @NotBlank(message = "Agent ID is required")
    private String agentId;

    // Getters and Setters
    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getSector() {
        return sector;
    }

    public void setSector(String sector) {
        this.sector = sector;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String[] getImages() {
        return images;
    }

    public void setImages(String[] images) {
        this.images = images;
    }

    public String getAgentContact() {
        return agentContact;
    }

    public void setAgentContact(String agentContact) {
        this.agentContact = agentContact;
    }

    public String getAgentId() {
        return agentId;
    }

    public void setAgentId(String agentId) {
        this.agentId = agentId;
    }

    @Override
    public String toString() {
        return "PropertyUploadRequest{" +
                "city='" + city + '\'' +
                ", area='" + area + '\'' +
                ", sector='" + sector + '\'' +
                ", address='" + address + '\'' +
                ", description='" + description + '\'' +
                ", images=" + String.join(", ", images) +
                ", agentContact='" + agentContact + '\'' +
                ", agentId='" + agentId + '\'' +
                '}';
    }
}


