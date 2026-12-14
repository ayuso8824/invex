package com.invex.practica.domain.exception;

public class JobException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public JobException() {
		super("Job name cannot be null");
	}
}
