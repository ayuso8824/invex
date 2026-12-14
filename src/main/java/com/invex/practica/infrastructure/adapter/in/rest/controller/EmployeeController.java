package com.invex.practica.infrastructure.adapter.in.rest.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.invex.practica.application.port.in.CreateEmployeeUseCase;
import com.invex.practica.application.port.in.DeleteEmployeeUseCase;
import com.invex.practica.application.port.in.FindEmployeeUseCase;
import com.invex.practica.application.port.in.UpdateEmployeeUseCase;
import com.invex.practica.domain.model.Employee;
import com.invex.practica.domain.model.PageResult;
import com.invex.practica.infrastructure.adapter.in.rest.dto.EmployeeRequest;
import com.invex.practica.infrastructure.adapter.in.rest.dto.EmployeeResponse;
import com.invex.practica.infrastructure.adapter.in.rest.mapper.EmployeeMapper;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/employees")
@RequiredArgsConstructor
@Validated
@Slf4j
public class EmployeeController {

	private final CreateEmployeeUseCase createEmployeeUseCase;
	private final UpdateEmployeeUseCase updateEmployeeUseCase;
	private final FindEmployeeUseCase findEmployeeUseCase;
	private final DeleteEmployeeUseCase deleteEmployeeUseCase;
	private final EmployeeMapper employeeMapper;

	@GetMapping
	public ResponseEntity<List<EmployeeResponse>> getEmployees() {
		log.info("get All Employees");
		return ResponseEntity.ok(employeeMapper.toDto(findEmployeeUseCase.findAllEmployees()));
	}

	@GetMapping("/pagination")
	public ResponseEntity<PageResult<EmployeeResponse>> getEmployeesPages(@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size) {
		PageResult<Employee> result = findEmployeeUseCase.findAllEmployees(page, size);
		PageResult<EmployeeResponse> response = new PageResult<>(employeeMapper.toDto(result.content()), result.page(),
				result.size(), result.totalElements(), result.totalPages());
		return ResponseEntity.ok(response);
	}

	@GetMapping("/{id}")
	public ResponseEntity<EmployeeResponse> getEmployee(@PathVariable long id) {
		return ResponseEntity.ok(employeeMapper.toDto(findEmployeeUseCase.findEmployee(id)));
	}

	@PostMapping
	public ResponseEntity<Boolean> employees(@RequestBody List<@Valid EmployeeRequest> employeeRequests) {
		List<Employee> employees = employeeMapper.toDomains(employeeRequests);
		return ResponseEntity.status(HttpStatus.CREATED).body(createEmployeeUseCase.createEmployees(employees));
	}

	@PostMapping("/employee")
	public ResponseEntity<EmployeeResponse> employee(@RequestBody @Valid EmployeeRequest employeeRequest) {
		Employee employee = employeeMapper.toDomain(employeeRequest);
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(employeeMapper.toDto(createEmployeeUseCase.createEmployee(employee)));
	}

	@PutMapping("/{id}")
	public ResponseEntity<EmployeeResponse> updateEmployee(@PathVariable Long id,
			@RequestBody EmployeeRequest request) {
		Employee updated = updateEmployeeUseCase.updateEmployee(id, employeeMapper.toUpdateDomain(request));
		return ResponseEntity.ok(employeeMapper.toDto(updated));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteEmployee(@PathVariable long id) {
		deleteEmployeeUseCase.deleteEmployee(id);
		return ResponseEntity.noContent().build();
	}

	@GetMapping("/search")
	public ResponseEntity<List<EmployeeResponse>> getEmployees(@RequestParam("name") String name) {
		return ResponseEntity.ok(employeeMapper.toDto(findEmployeeUseCase.findEmployees(name)));
	}
}
