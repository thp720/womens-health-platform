package com.womenshealth.security;

import java.time.Instant;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {
	private final SecretKey secretKey;
	private final long jwtExpiration;

	public JwtService(
			@Value("${jwt.secret}") String jwtSecret,
			@Value("${jwt.expiration}") long jwtExpiration) {
		this.secretKey = Keys.hmacShaKeyFor(Decoders.BASE64.decode(jwtSecret));
		this.jwtExpiration = jwtExpiration;
	}

	public String generateToken(String email) {
		Instant now = Instant.now();
		return Jwts.builder()
				.subject(email)
				.issuedAt(Date.from(now))
				.expiration(Date.from(now.plusMillis(jwtExpiration)))
				.signWith(secretKey)
				.compact();
	}

	public String extractEmail(String token) {
		return Jwts.parser()
				.verifyWith(secretKey)
				.build()
				.parseSignedClaims(token)
				.getPayload()
				.getSubject();
	}

	public boolean validateToken(String token) {
		try {
			Jwts.parser()
				.verifyWith(secretKey)
				.build()
				.parseSignedClaims(token);
			return true;
		} catch(Exception e) {
			return false;
		}
	}
}
