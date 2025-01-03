package com.propertyapp.property.entity;



import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document(collection = "agents")
public class Agent {
    @Id
    private String id;

    private String name;
    private String contactInfo;
    private List<String> skills;
    private List<String> appliedServices;

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getContactInfo() {
        return contactInfo;
    }

    public void setContactInfo(String contactInfo) {
        this.contactInfo = contactInfo;
    }

    public List<String> getSkills() {
        return skills;
    }

    public void setSkills(List<String> skills) {
        this.skills = skills;
    }

    public List<String> getAppliedServices() {
        return appliedServices;
    }

    public void setAppliedServices(List<String> appliedServices) {
        this.appliedServices = appliedServices;
    }
}

