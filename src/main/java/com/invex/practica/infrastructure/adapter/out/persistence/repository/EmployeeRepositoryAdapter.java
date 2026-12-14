package com.invex.practica.infrastructure.adapter.out.persistence.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.invex.practica.application.port.out.EmployeeRepositoryPort;
import com.invex.practica.domain.model.Employee;
import com.invex.practica.domain.model.PageResult;
import com.invex.practica.infrastructure.adapter.out.persistence.entity.EmployeeEntity;
import com.invex.practica.infrastructure.adapter.out.persistence.mapper.EmployeePersistenceMapper;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class EmployeeRepositoryAdapter implements EmployeeRepositoryPort {

	private final EmployeeRepository employeeRepository;
	private final EmployeePersistenceMapper employeePersistenceMapper;

	@Override
	@Transactional(readOnly = true)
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
	@Transactional
	public Employee updateEmployee(Employee employee) {
		EmployeeEntity entity = employeePersistenceMapper.toEntity(employee);
		return employeePersistenceMapper.toDomain(employeeRepository.save(entity));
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
	@Transactional(readOnly = true)
	public List<Employee> findAllEmployees() {
		return employeePersistenceMapper.toDomains(employeeRepository.findAll());
	}

	@Override
	@Transactional(readOnly = true)
	public List<Employee> findEmployees(String name) {
		return employeePersistenceMapper.toDomains(employeeRepository.findByNameContainingIgnoreCase(name));
	}

	@Override
	@Transactional
	public void createEmployees(List<Employee> employees) {
		List<EmployeeEntity> entities = employeePersistenceMapper.toEntities(employees);
		employeeRepository.saveAll(entities);
	}

	@Override
	@Transactional(readOnly = true)
	public PageResult<Employee> findAllEmployees(int page, int size) {
		Page<EmployeeEntity> entityPage = employeeRepository.findAll(PageRequest.of(page, size));
		List<Employee> employees = employeePersistenceMapper.toDomains(entityPage.getContent());
		return new PageResult<>(employees, entityPage.getNumber(), entityPage.getSize(), entityPage.getTotalElements(),
				entityPage.getTotalPages());
	}

}
