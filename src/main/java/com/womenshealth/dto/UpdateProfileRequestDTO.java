package com.womenshealth.dto;

import jakarta.validation.constraints.NotBlank;

public class UpdateProfileRequestDTO {
	@NotBlank(message = "Name is required")
	private String name;
	
	public UpdateProfileRequestDTO() {}
	
	public String getName() {
		return this.name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
}