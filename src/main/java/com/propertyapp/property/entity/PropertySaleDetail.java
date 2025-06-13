package com.propertyapp.property.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.math.BigDecimal;
import java.time.LocalDate;

@Document(collection = "property_sale_detail")
public class PropertySaleDetail {

	@Id
	private String id;

	private String username; // Buyer's username
	@Indexed(unique = true)
	private String contactNumber; // Buyer's contact number
	@Indexed(unique = true)
	private String email; // Buyer's email
	private BigDecimal salePrice; // Sale price of the property
	private LocalDate saleDate; // Date of sale
	@Field("userId")
	private String userId; // Agents Id who sale the property.
    private String propertyId;
	public String getPropertyId() {
		return propertyId;
	}

	public void setPropertyId(String propertyId) {
		this.propertyId = propertyId;
	}

	@DBRef
	private Property property;

	private boolean sold;
	
	 // Referral System Fields
    private boolean referralApplied = false;

    @Field("buyerId") // New field: who is buying the property
    private String buyerId;

	@DBRef
    private AppUser referredBy; // Who referred the buyer
    
    
    
    private BigDecimal finalPriceAfterDiscount;  // Price after applying all discounts
    private BigDecimal referralDiscountAmount = BigDecimal.ZERO; // Changed from double to BigDecimal
   
    public String getBuyerId() {
		return buyerId;
	}

	public void setBuyerId(String buyerId) {
		this.buyerId = buyerId;
	}
	public boolean isReferralApplied() {
		return referralApplied;
	}

	public void setReferralApplied(boolean referralApplied) {
		this.referralApplied = referralApplied;
	}

	public BigDecimal getFinalPriceAfterDiscount() {
		return finalPriceAfterDiscount;
	}

	public void setFinalPriceAfterDiscount(BigDecimal finalPriceAfterDiscount) {
		this.finalPriceAfterDiscount = finalPriceAfterDiscount;
	}

	public BigDecimal getReferralDiscountAmount() {
		return referralDiscountAmount;
	}

	public void setReferralDiscountAmount(BigDecimal referralDiscountAmount) {
		this.referralDiscountAmount = referralDiscountAmount;
	}

	public AppUser getReferredBy() {
		return referredBy;
	}

	public void setReferredBy(AppUser referredBy) {
		this.referredBy = referredBy;
	}

	public PropertySaleDetail() {
	}

	public PropertySaleDetail(String username, String contactNumber, String email, BigDecimal salePrice,
			LocalDate saleDate) {
		this.username = username;
		this.contactNumber = contactNumber;
		this.email = email;
		this.salePrice = salePrice;
		this.saleDate = saleDate;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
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

	public String getContactNumber() {
		return contactNumber;
	}

	public void setContactNumber(String contactNumber) {
		this.contactNumber = contactNumber;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public BigDecimal getSalePrice() {
		return salePrice;
	}

	public void setSalePrice(BigDecimal salePrice) {
		this.salePrice = salePrice;
	}

	public LocalDate getSaleDate() {
		return saleDate;
	}

	public void setSaleDate(LocalDate saleDate) {
		this.saleDate = saleDate;
	}

	public Property getProperty() {
		return property;
	}

	public void setProperty(Property property) {
		this.property = property;
	}

	public boolean isSold() {
		return sold;
	}

	public void setSold(boolean sold) {
		this.sold = sold;
	}

	    
//	    // Helper method to get buyer's identifier
//	    public String getBuyerIdentifier() {
//	        return this.username; // Using username as buyer ID
//	    }
//
//	    // Calculate final price after discounts
//	    public BigDecimal getFinalPrice() {
//	        if (finalPriceAfterDiscount != null) {
//	            return finalPriceAfterDiscount;
//	        }
//	        return salePrice != null ? salePrice : BigDecimal.ZERO;
//	    }
//
//	    // Apply referral discount (20%)
//	    public void applyReferralDiscount() {
//	        if (salePrice == null || referredBy == null) return;
//	        
//	        this.referralDiscountAmount = salePrice.multiply(new BigDecimal("0.20"));
//	        this.finalPriceAfterDiscount = salePrice.subtract(referralDiscountAmount);
//	        this.referralApplied = true;
//	    }
//
//	    // Apply available credit to this purchase
//	    public BigDecimal applyCredit(BigDecimal availableCredit) {
//	        BigDecimal maxApplicableCredit = getFinalPrice().multiply(new BigDecimal("0.20"));
//	        BigDecimal creditToApply = availableCredit.min(maxApplicableCredit);
//	        
//	        this.appliedCredit = creditToApply;
//	        this.finalPriceAfterDiscount = getFinalPrice().subtract(creditToApply);
//	        this.availableCreditBeforePurchase = availableCredit;
//	        
//	        return creditToApply;
//	    }
//
//	    // Get the referral commission amount (20% of sale)
//	    public BigDecimal calculateReferralCommission() {
//	        return salePrice.multiply(new BigDecimal("0.20"));
//	    }
	}


