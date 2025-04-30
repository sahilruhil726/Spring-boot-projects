package com.propertyapp.property.dto;

import javax.validation.constraints.NotBlank;

public class FinalizeSaleRequest {
    @NotBlank
    private String currentUserId;

	public String getCurrentUserId() {
		return currentUserId;
	}

	public void setCurrentUserId(String currentUserId) {
		this.currentUserId = currentUserId;
	}
    
}
