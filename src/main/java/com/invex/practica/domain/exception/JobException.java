package com.invex.practica.domain.exception;

public class JobException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public JobException() {
		super(ExceptionMessages.JOB_NULL_OR_EMPTY);
	}
}
