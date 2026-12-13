package com.womenshealth.dto;

public class ProfileResponseDTO {
	private Long id;
	private String name;
	private String email;
	
	public ProfileResponseDTO(Long id, String name, String email) {
		this.id = id;
		this.name = name;
		this.email = email;
	}
	
	public Long getId() {
		return this.id;
	}
	
	public String getName() {
		return this.name;
	}
	
	public String getEmail() {
		return this.email;
	}
}