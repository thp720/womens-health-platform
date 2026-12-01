package com.womenshealth.exception;

public class SymptomNotFoundException extends RuntimeException{

	public SymptomNotFoundException(String message) {
		super(message);
	}
}