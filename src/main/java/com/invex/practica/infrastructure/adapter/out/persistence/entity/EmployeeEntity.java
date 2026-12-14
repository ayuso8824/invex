package com.invex.practica.infrastructure.adapter.out.persistence.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Table(name = "employee", indexes = { @Index(name = "idx_employee_name", columnList = "name") })
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@Column(name = "name", nullable = false)
	private String name;

	@Column(name = "middle_name", nullable = true)
	private String middleName;

	@Column(name = "last_name", nullable = false)
	private String lastName;

	@Column(name = "mother_last_name", nullable = true)
	private String motherLastName;

	@Column(name = "age", nullable = true)
	private int age;

	@Column(name = "sex", nullable = true)
	private String sex;

	@Column(name = "birth_date", nullable = false)
	private LocalDate birthDate;

	@Column(name = "job", nullable = false)
	private String job;

	@CreationTimestamp
	@Column(name = "date_time", nullable = false, updatable = false)
	private LocalDateTime dateTime;

	@Column(name = "state", nullable = false)
	private boolean state;

}
