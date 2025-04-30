package com.propertyapp.property.dto;

public class PropertyWithStatusDTO {
	private String id;
	private String propertyName;
	private String propertyType;
	private Double amount;
	private String description;
	private String city;
	private String area;
	private String sector;
	private String address;
	private String agentName;
	private String agentMobile;
	private String soldStatusMessage;

	public PropertyWithStatusDTO(String id, String propertyName, String propertyType, Double amount, String description,
			String city, String area, String sector, String address, String agentName, String agentMobile,
			String soldStatusMessage) {
		this.id = id;
		this.propertyName = propertyName;
		this.propertyType = propertyType;
		this.amount = amount;
		this.description = description;
		this.city = city;
		this.area = area;
		this.sector = sector;
		this.address = address;
		this.agentName = agentName;
		this.agentMobile = agentMobile;
		this.soldStatusMessage = soldStatusMessage;
	}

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

	public String getSoldStatusMessage() {
		return soldStatusMessage;
	}

	public void setSoldStatusMessage(String soldStatusMessage) {
		this.soldStatusMessage = soldStatusMessage;
	}

}
