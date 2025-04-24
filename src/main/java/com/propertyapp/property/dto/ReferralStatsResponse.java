package com.propertyapp.property.dto;

public class ReferralStatsResponse {
    private String username;
    private String referralLink;
    private String referredBy;
    private int totalReferrals;
    private double totalEarnings;

    public ReferralStatsResponse() {
    }

    public ReferralStatsResponse(String username, String referralLink, String referredBy, int totalReferrals, double totalEarnings) {
        this.username = username;
        this.referralLink = referralLink;
        this.referredBy = referredBy;
        this.totalReferrals = totalReferrals;
        this.totalEarnings = totalEarnings;
    }

    // Getters and Setters

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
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

    public int getTotalReferrals() {
        return totalReferrals;
    }

    public void setTotalReferrals(int totalReferrals) {
        this.totalReferrals = totalReferrals;
    }

    public double getTotalEarnings() {
        return totalEarnings;
    }

    public void setTotalEarnings(double totalEarnings) {
        this.totalEarnings = totalEarnings;
    }
}

