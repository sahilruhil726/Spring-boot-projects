package com.propertyapp.property.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Arrays;

@Document(collection = "properties")
public class Property {

    @Id
    private String id;
    private String city;
    private String area;
    private String sector;
    private String address;
    private String description;
    private String[] images;
    private String agentContact;
    private String agentId;
   

   
    public Property() {
    }

   
    public Property(String id, String city, String area, String sector, String address, 
                    String description, String[] images, String agentContact,String agentId) {
        this.id = id;
        this.city = city;
        this.area = area;
        this.sector = sector;
        this.address = address;
        this.description = description;
        this.images = images;
        this.agentContact = agentContact;
        this.agentId = agentId;
        
    }

   


	
    public String getAgentId() {
		return agentId;
	}


	public void setAgentId(String agentId) {
		this.agentId = agentId;
	}


	public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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


	@Override
	public String toString() {
		return "Property [id=" + id + ", city=" + city + ", area=" + area + ", sector=" + sector + ", address="
				+ address + ", description=" + description + ", images=" + Arrays.toString(images) + ", agentContact="
				+ agentContact + ", agentId=" + agentId + "]";
	}


	


	

    // toString Method (Optional, for Debugging)


}
