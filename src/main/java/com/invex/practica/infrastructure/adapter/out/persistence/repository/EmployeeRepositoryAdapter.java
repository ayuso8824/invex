package com.invex.practica.infrastructure.adapter.out.persistence.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.invex.practica.application.port.out.EmployeeRepositoryPort;
import com.invex.practica.domain.model.Employee;
import com.invex.practica.domain.model.PageResult;
import com.invex.practica.infrastructure.adapter.out.persistence.entity.EmployeeEntity;
import com.invex.practica.infrastructure.adapter.out.persistence.mapper.EmployeePersistenceMapper;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class EmployeeRepositoryAdapter implements EmployeeRepositoryPort {

	private final EmployeeRepository employeeRepository;
	private final EmployeePersistenceMapper employeePersistenceMapper;

	@Override
	public Optional<Employee> findEmployee(long id) {
		return employeeRepository.findById(id).map(employeePersistenceMapper::toDomain);
	}

	@Override
	@Transactional
	public Employee createEmployee(Employee employee) {
		EmployeeEntity entity = employeePersistenceMapper.toEntity(employee);
		EmployeeEntity employeeEntity = employeeRepository.save(entity);
		return employeePersistenceMapper.toDomain(employeeEntity);
	}

	@Override
	public Employee updateEmployee(Employee employee) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	@Transactional
	public boolean deleteEmployee(long id) {
		return employeeRepository.findById(id).map(entity -> {
			employeeRepository.delete(entity);
			return true;
		}).orElse(false);
	}

	@Override
	public List<Employee> findAllEmployees() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Employee> findEmployees(String name) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void createEmployees(List<Employee> employees) {
		List<EmployeeEntity> entities = employeePersistenceMapper.toEntities(employees);
		employeeRepository.saveAll(entities);
	}

	@Override
	public PageResult<Employee> findAllEmployees(int page, int size) {
		// TODO Auto-generated method stub
		return null;
	}

}
