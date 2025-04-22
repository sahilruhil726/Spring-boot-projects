package com.propertyapp.property.entity;


import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "services") // MongoDB Collection Name
public class Service {

    @Id
    private String id; // MongoDB stores ID as String (ObjectId)

    private String serviceType; // Plumbing, Electrician, AC Servicing, Carpentry

    private String agentFirmName; // SMT Enterprises

    private Double amount;// Service price
    

    private String mobileNumber;
    
    public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	private String userId;


    // ✅ Constructors

    public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}

    // ✅ Constructors
    public Service() {
    }

    public Service(String serviceType, String agentFirmName, Double amount) {
        this.serviceType = serviceType;
        this.agentFirmName = agentFirmName;
        this.amount = amount;
    }

    // ✅ Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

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

    // ✅ ToString (For Logging)
    @Override
    public String toString() {
        return "ServiceEntity{" +
                "id='" + id + '\'' +
                ", serviceType='" + serviceType + '\'' +
                ", agentFirmName='" + agentFirmName + '\'' +
                ", amount=" + amount +
                '}';
    }
}

