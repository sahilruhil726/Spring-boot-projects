package com.propertyapp.property.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

@Document(collection = "referrals")
public class Referral {

    @Id
    private String id; // Unique identifier for each referral
    private String referrerId; // ID of the user/agent who shared the referral link
    private String refereeId; // ID of the user who used the referral link (if successful)
    private String referralLink; // Unique referral link
    private boolean successful; // Whether the referral was successful
    private double commissionAmount; // Commission amount earned if successful
    private Date createdAt; // Timestamp of when the referral was created

    // Default Constructor
    public Referral() {
    }

    // Parameterized Constructor
    public Referral(String referrerId, String refereeId, String referralLink, boolean successful, double commissionAmount, Date createdAt) {
        this.referrerId = referrerId;
        this.refereeId = refereeId;
        this.referralLink = referralLink;
        this.successful = successful;
        this.commissionAmount = commissionAmount;
        this.createdAt = createdAt;
    }

    // Getters and Setters

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getReferrerId() {
        return referrerId;
    }

    public void setReferrerId(String referrerId) {
        this.referrerId = referrerId;
    }

    public String getRefereeId() {
        return refereeId;
    }

    public void setRefereeId(String refereeId) {
        this.refereeId = refereeId;
    }

    public String getReferralLink() {
        return referralLink;
    }

    public void setReferralLink(String referralLink) {
        this.referralLink = referralLink;
    }

    public boolean isSuccessful() {
        return successful;
    }

    public void setSuccessful(boolean successful) {
        this.successful = successful;
    }

    public double getCommissionAmount() {
        return commissionAmount;
    }

    public void setCommissionAmount(double commissionAmount) {
        this.commissionAmount = commissionAmount;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "Referral{" +
                "id='" + id + '\'' +
                ", referrerId='" + referrerId + '\'' +
                ", refereeId='" + refereeId + '\'' +
                ", referralLink='" + referralLink + '\'' +
                ", successful=" + successful +
                ", commissionAmount=" + commissionAmount +
                ", createdAt=" + createdAt +
                '}';
    }
}
