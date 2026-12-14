package com.invex.practica.infrastructure.adapter.in.rest.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmployeeResponse {

	private long id;
	private String name;
	private String middleName;
	private String lastName;
	private String motherLastName;
	private int age;
	private String sex;
	private LocalDate birthDate;
	private String job;
	private LocalDateTime dateTime;
	private boolean state;

}
