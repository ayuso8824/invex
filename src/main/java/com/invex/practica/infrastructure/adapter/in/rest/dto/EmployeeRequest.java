package com.invex.practica.infrastructure.adapter.in.rest.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmployeeRequest {

	@NotBlank
	private String name;
	private String middleName;
	@NotBlank
	private String lastName;
	private String motherLastName;
	private String sex;
	@NotNull
	private LocalDate birthDate;
	@NotBlank
	private String job;

}
