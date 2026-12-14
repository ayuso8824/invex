package com.invex.practica.domain.exception;

public class LastNameException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public LastNameException() {
		super(ExceptionMessages.LAST_NAME_NULL_OR_EMPTY);
	}
}
