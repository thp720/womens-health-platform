package com.womenshealth.dto;

public class LoginResponseDTO {
	private Long id;
	private String name;
	private String token;

	public LoginResponseDTO(Long id, String name, String token) {
		this.id = id;
		this.name = name;
		this.token = token;
	}

	public Long getId() {
		return this.id;
	}

	public String getName() {
		return this.name;
	}

	public String getToken() {
		return this.token;
	}
}
