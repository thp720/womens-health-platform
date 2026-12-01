package com.womenshealth.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.womenshealth.dto.LoginResponseDTO;
import com.womenshealth.dto.RegisterResponseDTO;
import com.womenshealth.entity.User;
import com.womenshealth.repository.UserRepository;
import com.womenshealth.security.JwtService;
import com.womenshealth.exception.EmailAlreadyExistsException;
import com.womenshealth.exception.InvalidCredentialsException;

@Service
public class UserService {

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	private final JwtService jwtService;

	public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
		this.jwtService = jwtService;
	}

	public RegisterResponseDTO registerUser(String name, String email, String password, String confirmPassword) {
		if(!password.equals(confirmPassword)) {
			throw new IllegalArgumentException("Passwords do not match");
		}
		if(userRepository.existsByEmail(email)) {
			throw new EmailAlreadyExistsException("Email is already registered");
		}
		String hashedPassword = passwordEncoder.encode(password);
		User user = new User(name, email, hashedPassword);
		User saved = userRepository.save(user);
		return new RegisterResponseDTO(saved.getId(),saved.getName(),saved.getEmail());
	}

	public LoginResponseDTO loginUser(String email, String password) {
		User user = userRepository.findByEmail(email)
					.orElseThrow(() -> new InvalidCredentialsException("Invalid email or password"));
		if(!passwordEncoder.matches(password, user.getPassword())) {
			throw new InvalidCredentialsException("Invalid email or password");
		}
		return new LoginResponseDTO(
				user.getId(),
				user.getName(),
				jwtService.generateToken(email));
	}
}
