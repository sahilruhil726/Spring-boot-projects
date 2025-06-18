package com.propertyapp.property.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.ReadOnlyProperty;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "appusers")
public class AppUser {
	@Id
	private String id;
	@Indexed(unique = true)
	private String username;
	private String password;

	private String role;

	private boolean approved = true;

	private List<String> propertySaleDetails;

	private String approvedByAdminId;
	private String createdByAdminId;

	private String referralLink;
	private String referredBy;
	private double totalEarnings;
	private String email;
	private byte[] ProfileImage;
	private String mobilenumber;
	private String referralCode;

	private String serviceType;
	
	private boolean isSubscribed = false;
	
	private LocalDate SubscriptionStartDate;
	
	private LocalDate SubscriptionEndDate;
	
	
	public LocalDate getSubscriptionStartDate() {
		return SubscriptionStartDate;
	}
	public void setSubscriptionStartDate(LocalDate subscriptionStartDate) {
		SubscriptionStartDate = subscriptionStartDate;
	}
	public LocalDate getSubscriptionEndDate() {
		return SubscriptionEndDate;
	}
	public void setSubscriptionEndDate(LocalDate subscriptionEndDate) {
		SubscriptionEndDate = subscriptionEndDate;
	}
	public boolean isSubscribed() {
		return isSubscribed;
	}
	public void setSubscribed(boolean isSubscribed) {
		this.isSubscribed = isSubscribed;
	}
	public String getReferralCode() {
		return referralCode;
	}
	private String ProfileImageContentType;
	public String getProfileImageContentType() {
		return ProfileImageContentType;

	}

	public void setProfileImageContentType(String profileImageContentType) {
		ProfileImageContentType = profileImageContentType;
	}

	// Getters and Setters
	public String getServiceType() {
		return serviceType;
	}

	public void setServiceType(String serviceType) {
		this.serviceType = serviceType;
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

	public void setReferredBy(String referrer) {
		this.referredBy = referrer;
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

	public List<String> getPropertySaleDetails() {
		return propertySaleDetails;
	}

	public void setPropertySaleDetails(List<String> propertySaleDetails) {
		this.propertySaleDetails = propertySaleDetails;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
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

	public byte[] getProfileImage() {
		return ProfileImage;
	}

	public void setProfileImage(byte[] bs) {
		ProfileImage = bs;
	}


	public void setReferralCode(String referralCode) {
		this.referralCode = referralCode;
	}

}
