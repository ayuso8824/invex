package com.invex.practica.domain.exception;

public class NameException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public NameException() {
		super("Name cannot be null");
	}
}
