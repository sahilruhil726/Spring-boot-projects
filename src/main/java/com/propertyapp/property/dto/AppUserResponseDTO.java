package com.propertyapp.property.dto;

public class AppUserResponseDTO {
	private String id;
	private String username;
	private String role;
	private boolean approved;

	private String approvedByAdminId;
	private String createdByAdminId;

	private String referralLink;
	private String referredBy;
	private double totalEarnings;
	private String email;

	private String mobilenumber;

	private String serviceType;

	
	public String getApprovedByAdminId() {
		return approvedByAdminId;
	}

	public void setApprovedByAdminId(String approvedByAdminId) {
		this.approvedByAdminId = approvedByAdminId;
	}

	public String getCreatedByAdminId() {
		return createdByAdminId;
	}

	public void setCreatedByAdminId(String createdByAdminId) {
		this.createdByAdminId = createdByAdminId;
	}

	public String getReferralLink() {
		return referralLink;
	}

	public void setReferralLink(String referralLink) {
		this.referralLink = referralLink;
	}

	public String getReferredBy() {
		return referredBy;
	}

	public void setReferredBy(String referredBy) {
		this.referredBy = referredBy;
	}

	public double getTotalEarnings() {
		return totalEarnings;
	}

	public void setTotalEarnings(double totalEarnings) {
		this.totalEarnings = totalEarnings;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getMobilenumber() {
		return mobilenumber;
	}

	public void setMobilenumber(String mobilenumber) {
		this.mobilenumber = mobilenumber;
	}

	public String getServiceType() {
		return serviceType;
	}

	public void setServiceType(String serviceType) {
		this.serviceType = serviceType;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public AppUserResponseDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public AppUserResponseDTO(String id, String username, String role, boolean approved) {
		super();
		this.id = id;
		this.username = username;
		this.role = role;
		this.approved = approved;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public boolean isApproved() {
		return approved;
	}

	public void setApproved(boolean approved) {
		this.approved = approved;
	}

}
