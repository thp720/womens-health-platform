package com.womenshealth.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;

import com.womenshealth.service.UserService;

import jakarta.validation.Valid;

import com.womenshealth.dto.LoginRequestDTO;
import com.womenshealth.dto.LoginResponseDTO;
import com.womenshealth.dto.RegisterRequestDTO;
import com.womenshealth.dto.RegisterResponseDTO;

@RestController
@RequestMapping("/users")
public class UserController {

	private final UserService userService;

	public UserController(UserService userService) {
		this.userService = userService;
	}

	@PostMapping("/register")
	@ResponseStatus(HttpStatus.CREATED)
	public RegisterResponseDTO registerUser(@RequestBody @Valid RegisterRequestDTO request) {
		return userService.registerUser(request.getName(), request.getEmail(), request.getPassword(), request.getConfirmPassword());
	}

	@PostMapping("/login")
	public LoginResponseDTO loginUser(@RequestBody @Valid LoginRequestDTO request) {
		return userService.loginUser(request.getEmail(), request.getPassword());
	}
}