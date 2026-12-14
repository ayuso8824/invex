package com.invex.practica.infrastructure.adapter.in.rest.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.invex.practica.domain.exception.BirthDateException;
import com.invex.practica.domain.exception.JobException;
import com.invex.practica.domain.exception.LastNameException;
import com.invex.practica.domain.exception.NameException;
import com.invex.practica.domain.exception.NotFoundEmployeeException;

import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> handleMethodArgumentNotValid(MethodArgumentNotValidException ex) {
		log.error("Error in handleMethodArgumentNotValid", ex);
		Map<String, String> errors = new HashMap<>();
		ex.getBindingResult().getFieldErrors()
				.forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
	}

	@ExceptionHandler(ConstraintViolationException.class)
	public ResponseEntity<Map<String, String>> handleConstraintViolation(ConstraintViolationException ex) {
		log.error("Error in handleConstraintViolation", ex);
		Map<String, String> errors = new HashMap<>();
		ex.getConstraintViolations()
				.forEach(violation -> errors.put(violation.getPropertyPath().toString(), violation.getMessage()));
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
	}

	@ExceptionHandler({ NameException.class, LastNameException.class, BirthDateException.class, JobException.class })
	public ResponseEntity<Map<String, String>> handleDomainValidationExceptions(RuntimeException ex) {
		log.error("Error in handleDomainValidationExceptions", ex);
		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
				.body(Map.of("error", ex.getClass().getSimpleName(), "message", ex.getMessage()));
	}

	@ExceptionHandler(NotFoundEmployeeException.class)
	public ResponseEntity<Map<String, String>> handleNotFoundException(NotFoundEmployeeException ex) {
		log.error("Error in handleNotFoundException", ex);
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
				.body(Map.of("error", ex.getClass().getSimpleName(), "message", ex.getMessage()));
	}

}
