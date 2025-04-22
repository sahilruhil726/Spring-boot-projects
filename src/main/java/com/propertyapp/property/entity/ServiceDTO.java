package com.propertyapp.property.entity;

public class ServiceDTO {

    private String serviceType;
    private String agentFirmName;
    private Double amount;
    private String mobileNumber;

  

    public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	// Getters and setters
    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public String getAgentFirmName() {
        return agentFirmName;
    }

    public void setAgentFirmName(String agentFirmName) {
        this.agentFirmName = agentFirmName;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }
}

