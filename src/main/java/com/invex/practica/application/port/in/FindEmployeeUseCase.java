package com.invex.practica.application.port.in;

import java.util.List;

import com.invex.practica.domain.model.Employee;
import com.invex.practica.domain.model.PageResult;

public interface FindEmployeeUseCase {

	List<Employee> findAllEmployees();

	Employee findEmployee(long id);

	List<Employee> findEmployees(String name);

	PageResult<Employee> findAllEmployees(int page, int size);

}
