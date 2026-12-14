package com.invex.practica.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.invex.practica.application.port.out.EmployeeRepositoryPort;
import com.invex.practica.application.service.EmployeeService;

@Configuration
public class BeanConfig {

	@Bean
	EmployeeService employeeBean(EmployeeRepositoryPort employeeRepositoryPort) {
		return new EmployeeService(employeeRepositoryPort);
	}

}
