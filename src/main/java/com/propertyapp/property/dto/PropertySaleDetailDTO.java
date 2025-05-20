package com.propertyapp.property.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class PropertySaleDetailDTO {

    private String id;
    private String username;
    private String contactNumber;
    private String email;
    private BigDecimal salePrice;
    private LocalDate saleDate;

    private String propertyId; // Property ID associated with the sale
    private String buyerId; // ID of buyer (AppUser)

    private boolean referralApplied;
    private BigDecimal referralDiscountAmount;
    private BigDecimal finalPriceAfterDiscount;

    private String userId; // Agent who facilitated the sale
    private String propertyName; // Optional, for frontend display
    private String referredById; // The referrer's ID (AppUser)

    // Getters and setters for the fields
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

    public String getPropertyId() {
        return propertyId;
    }

    public void setPropertyId(String propertyId) {
        this.propertyId = propertyId;
    }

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

    public BigDecimal getReferralDiscountAmount() {
        return referralDiscountAmount;
    }

    public void setReferralDiscountAmount(BigDecimal referralDiscountAmount) {
        this.referralDiscountAmount = referralDiscountAmount;
    }

    public BigDecimal getFinalPriceAfterDiscount() {
        return finalPriceAfterDiscount;
    }

    public void setFinalPriceAfterDiscount(BigDecimal finalPriceAfterDiscount) {
        this.finalPriceAfterDiscount = finalPriceAfterDiscount;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getPropertyName() {
        return propertyName;
    }

    public void setPropertyName(String propertyName) {
        this.propertyName = propertyName;
    }

    public String getReferredById() {
        return referredById;
    }

    public void setReferredById(String referredById) {
        this.referredById = referredById;
    }
}
