package com.invex.practica.domain.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;

import com.invex.practica.domain.exception.BirthDateException;
import com.invex.practica.domain.exception.JobException;
import com.invex.practica.domain.exception.LastNameException;
import com.invex.practica.domain.exception.NameException;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class Employee {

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

	// Create
	public Employee(String name, String middleName, String lastName, String motherLastName, String sex,
			LocalDate birthDate, String job) {
		super();
		if (name == null || name.equals("")) {
			throw new NameException();
		}
		if (lastName == null || lastName.equals("")) {
			throw new LastNameException();
		}
		if (birthDate == null) {
			throw new BirthDateException();
		}
		if (job == null || job.equals("")) {
			throw new JobException();
		}
		this.name = name;
		this.middleName = middleName;
		this.lastName = lastName;
		this.motherLastName = motherLastName;
		this.sex = sex;
		this.birthDate = birthDate;
		this.job = job;
		this.age = ageCalculator();
		this.dateTime = LocalDateTime.now();
		this.state = true;
	}

	public void update(String name, String middleName, String lastName, String motherLastName, String sex,
			LocalDate birthDate, String job) {
		if (name != null && !name.isBlank()) {
			this.name = name;
		}
		if (middleName != null) {
			this.middleName = middleName;
		}
		if (lastName != null && !lastName.isBlank()) {
			this.lastName = lastName;
		}
		if (motherLastName != null) {
			this.motherLastName = motherLastName;
		}
		if (sex != null) {
			this.sex = sex;
		}
		if (birthDate != null) {
			this.birthDate = birthDate;
			this.age = ageCalculator();
		}
		if (job != null && !job.isBlank()) {
			this.job = job;
		}
	}

	public int ageCalculator() {
		return Period.between(birthDate, LocalDate.now()).getYears();
	}

}
