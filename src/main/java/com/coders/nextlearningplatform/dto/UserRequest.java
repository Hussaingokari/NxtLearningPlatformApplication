package com.coders.nextlearningplatform.dto;

public class UserRequest {
	private String name;
    private String email;
    private String password;
    private String role;
    
    private String adminSecret; // optional
    
	public String getAdminSecret() {
		return adminSecret;
	}
	public UserRequest(String name, String email, String password, String role, String adminSecret) {
		super();
		this.name = name;
		this.email = email;
		this.password = password;
		this.role = role;
		this.adminSecret = adminSecret;
	}
	public void setAdminSecret(String adminSecret) {
		this.adminSecret = adminSecret;
	}
	public UserRequest() {
		super();
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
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
    
}
