package com.propertyapp.property.dto;

import java.util.Set;

import com.propertyapp.property.entity.PropertySaleDetail;

import java.util.List;

public class PropertyWithStatusDTO {
    private String id;
    private String propertyName;
    private String[] mediaUrls;
    private String propertyType;
    private Double amount;
    private String description;
    private String city;
    private String area;
    private String sector;
    private String address;
    private String agentName;
    private String agentMobile;
    private String userId;
    private boolean isSold;
    private Set<String> viewedByUsers;
    private List<PropertySaleDetail> propertySaleDetails;
    private String soldStatusMessage;

    public PropertyWithStatusDTO(String id, String propertyName, String[] mediaUrls, String propertyType, 
            Double amount, String description, String city, String area, String sector, String address, 
            String agentName, String agentMobile, String userId, boolean isSold, Set<String> viewedByUsers, 
            List<PropertySaleDetail> propertySaleDetails, String soldStatusMessage) {
        this.id = id;
        this.propertyName = propertyName;
        this.mediaUrls = mediaUrls;
        this.propertyType = propertyType;
        this.amount = amount;
        this.description = description;
        this.city = city;
        this.area = area;
        this.sector = sector;
        this.address = address;
        this.agentName = agentName;
        this.agentMobile = agentMobile;
        this.userId = userId;
        this.isSold = isSold;
        this.viewedByUsers = viewedByUsers;
        this.propertySaleDetails = propertySaleDetails;
        this.soldStatusMessage = soldStatusMessage;
    }

    // Getters and Setters for all fields
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPropertyName() {
        return propertyName;
    }

    public void setPropertyName(String propertyName) {
        this.propertyName = propertyName;
    }

    public String[] getMediaUrls() {
        return mediaUrls;
    }

    public void setMediaUrls(String[] mediaUrls) {
        this.mediaUrls = mediaUrls;
    }

    public String getPropertyType() {
        return propertyType;
    }

    public void setPropertyType(String propertyType) {
        this.propertyType = propertyType;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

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

    public String getAgentName() {
        return agentName;
    }

    public void setAgentName(String agentName) {
        this.agentName = agentName;
    }

    public String getAgentMobile() {
        return agentMobile;
    }

    public void setAgentMobile(String agentMobile) {
        this.agentMobile = agentMobile;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public boolean isSold() {
        return isSold;
    }

    public void setSold(boolean isSold) {
        this.isSold = isSold;
    }

    public Set<String> getViewedByUsers() {
        return viewedByUsers;
    }

    public void setViewedByUsers(Set<String> viewedByUsers) {
        this.viewedByUsers = viewedByUsers;
    }

    public List<PropertySaleDetail> getPropertySaleDetails() {
        return propertySaleDetails;
    }

    public void setPropertySaleDetails(List<PropertySaleDetail> propertySaleDetails) {
        this.propertySaleDetails = propertySaleDetails;
    }

    public String getSoldStatusMessage() {
        return soldStatusMessage;
    }

    public void setSoldStatusMessage(String soldStatusMessage) {
        this.soldStatusMessage = soldStatusMessage;
    }
}
