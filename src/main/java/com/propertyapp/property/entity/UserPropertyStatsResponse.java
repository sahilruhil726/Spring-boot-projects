package com.propertyapp.property.entity;

public class UserPropertyStatsResponse {

    private String username;
    private long propertyUploadCount;
    private long totalViewsCount;
    private long salesFinalizedCount;
    

    public UserPropertyStatsResponse() {
    }

    public UserPropertyStatsResponse(String username, long propertyUploadCount, long totalViewsCount,long salesFinalizedCount) {
        this.username = username;
        this.propertyUploadCount = propertyUploadCount;
        this.totalViewsCount = totalViewsCount;
        this.salesFinalizedCount = salesFinalizedCount;
    }

    // Getters & Setters

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public long getPropertyUploadCount() {
        return propertyUploadCount;
    }

    public void setPropertyUploadCount(long propertyUploadCount) {
        this.propertyUploadCount = propertyUploadCount;
    }

    public long getTotalViewsCount() {
        return totalViewsCount;
    }

    public void setTotalViewsCount(long totalViewsCount) {
        this.totalViewsCount = totalViewsCount;
    }
    public long getSalesFinalizedCount() {
        return salesFinalizedCount;
    }

    public void setSalesFinalizedCount(long salesFinalizedCount) {
        this.salesFinalizedCount = salesFinalizedCount;
    }
}

