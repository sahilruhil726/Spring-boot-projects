package com.propertyapp.property.dto;

public class ReferralCreditDTO {
    private String referrerId;
    private double creditAmount;
    private String propertySaleId;
	public String getReferrerId() {
		return referrerId;
	}
	public void setReferrerId(String referrerId) {
		this.referrerId = referrerId;
	}
	public double getCreditAmount() {
		return creditAmount;
	}
	public void setCreditAmount(double creditAmount) {
		this.creditAmount = creditAmount;
	}
	public String getPropertySaleId() {
		return propertySaleId;
	}
	public void setPropertySaleId(String propertySaleId) {
		this.propertySaleId = propertySaleId;
	}
    

}
