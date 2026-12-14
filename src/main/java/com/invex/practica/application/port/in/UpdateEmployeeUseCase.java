package com.invex.practica.application.port.in;

import com.invex.practica.domain.model.Employee;

public interface UpdateEmployeeUseCase {

	Employee updateEmployee(long id, Employee employee);

}
