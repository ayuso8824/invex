package com.invex.practica.domain.exception;

public class BirthDateException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public BirthDateException() {
		super("Birthdate name cannot be null");
	}
}
