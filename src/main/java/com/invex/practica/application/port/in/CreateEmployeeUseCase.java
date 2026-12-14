package com.invex.practica.application.port.in;

import java.util.List;

import com.invex.practica.domain.model.Employee;

public interface CreateEmployeeUseCase {

	Employee createEmployee(Employee employee);

	boolean createEmployees(List<Employee> employees);

}
