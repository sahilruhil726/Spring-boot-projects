package com.propertyapp.property.dto;
public class AppUserResponseDTO {
    private String id;
    private String username;
    private String role;
    private boolean approved;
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
