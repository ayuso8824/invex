package com.invex.practica.domain.exception;

public class LastNameException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public LastNameException() {
		super("Last name cannot be null");
	}
}
