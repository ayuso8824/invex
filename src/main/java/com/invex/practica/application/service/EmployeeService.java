package com.invex.practica.application.service;

import java.util.List;

import com.invex.practica.application.port.in.CreateEmployeeUseCase;
import com.invex.practica.application.port.in.DeleteEmployeeUseCase;
import com.invex.practica.application.port.in.FindEmployeeUseCase;
import com.invex.practica.application.port.in.UpdateEmployeeUseCase;
import com.invex.practica.application.port.out.EmployeeRepositoryPort;
import com.invex.practica.domain.exception.NotFoundEmployeeException;
import com.invex.practica.domain.model.Employee;
import com.invex.practica.domain.model.PageResult;

public class EmployeeService
		implements CreateEmployeeUseCase, DeleteEmployeeUseCase, FindEmployeeUseCase, UpdateEmployeeUseCase {

	private final EmployeeRepositoryPort employeeRepositoryPort;

	public EmployeeService(EmployeeRepositoryPort employeeRepositoryPort) {
		super();
		this.employeeRepositoryPort = employeeRepositoryPort;
	}

	@Override
	public Employee updateEmployee(long id, Employee employee) {
		Employee employeeFind = this.findEmployee(id);
		employeeFind.update(employee.getName(), employee.getMiddleName(), employee.getLastName(),
				employee.getMotherLastName(), employee.getSex(), employee.getBirthDate(), employee.getJob());
		return employeeRepositoryPort.updateEmployee(employeeFind);
	}

	@Override
	public List<Employee> findAllEmployees() {
		return employeeRepositoryPort.findAllEmployees();
	}

	@Override
	public Employee findEmployee(long id) {
		return employeeRepositoryPort.findEmployee(id).orElseThrow(NotFoundEmployeeException::new);
	}

	@Override
	public List<Employee> findEmployees(String name) {
		return employeeRepositoryPort.findEmployees(name);
	}

	@Override
	public boolean deleteEmployee(long id) {
		return employeeRepositoryPort.deleteEmployee(id);
	}

	@Override
	public Employee createEmployee(Employee employee) {
		return employeeRepositoryPort.createEmployee(employee);
	}

	@Override
	public boolean createEmployees(List<Employee> employees) {
		employeeRepositoryPort.createEmployees(employees);
		return true;
	}

	@Override
	public PageResult<Employee> findAllEmployees(int page, int size) {
		return employeeRepositoryPort.findAllEmployees(page, size);
	}

}
