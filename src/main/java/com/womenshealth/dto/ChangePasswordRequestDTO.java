package com.womenshealth.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ChangePasswordRequestDTO {
	@NotBlank(message = "Current password is required")
	private String currentPassword;
	
	@NotBlank(message = "New password is required")
	@Size(min = 8, message = "New password must contain at least 8 characters")
	private String newPassword;
	
	@NotBlank(message = "Confirm password is required")
	@Size(min = 8, message = "Confirm password must contain at least 8 characters")
	private String confirmPassword;
	
	public ChangePasswordRequestDTO() {}
	
	public String getCurrentPassword() {
		return this.currentPassword;
	}
	
	public void setCurrentPassword(String currentPassword) {
		this.currentPassword = currentPassword;
	}
	
	public String getNewPassword() {
		return this.newPassword;
	}
	
	public void setNewPassword(String newPassword) {
		this.newPassword = newPassword;
	}
	
	public String getConfirmPassword() {
		return this.confirmPassword;
	}
	
	public void setConfirmPassword(String confirmPassword) {
		this.confirmPassword = confirmPassword;
	}
}