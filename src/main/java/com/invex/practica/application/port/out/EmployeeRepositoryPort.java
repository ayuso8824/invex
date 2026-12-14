package com.invex.practica.application.port.out;

import java.util.List;
import java.util.Optional;

import com.invex.practica.domain.model.Employee;
import com.invex.practica.domain.model.PageResult;

public interface EmployeeRepositoryPort {

	Optional<Employee> findEmployee(long id);

	Employee createEmployee(Employee employee);

	Employee updateEmployee(Employee employee);

	boolean deleteEmployee(long id);

	List<Employee> findAllEmployees();

	List<Employee> findEmployees(String name);

	void createEmployees(List<Employee> employees);
	
	PageResult<Employee> findAllEmployees(int page, int size);
}
