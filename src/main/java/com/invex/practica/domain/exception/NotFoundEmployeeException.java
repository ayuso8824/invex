package com.invex.practica.domain.exception;

public class NotFoundEmployeeException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public NotFoundEmployeeException() {
		super("Not found employee");
	}
}
