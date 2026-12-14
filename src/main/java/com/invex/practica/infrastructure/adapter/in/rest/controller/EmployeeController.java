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

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/employees")
@RequiredArgsConstructor
@Validated
@Slf4j
@Tag(name = "Empleados", description = "Operaciones CRUD, búsqueda y paginación para la gestión de empleados")
public class EmployeeController {

	private final CreateEmployeeUseCase createEmployeeUseCase;
	private final UpdateEmployeeUseCase updateEmployeeUseCase;
	private final FindEmployeeUseCase findEmployeeUseCase;
	private final DeleteEmployeeUseCase deleteEmployeeUseCase;
	private final EmployeeMapper employeeMapper;

	@Operation(summary = "Listar todos los empleados", description = "Devuelve el listado completo de empleados registrados.")
	@ApiResponse(responseCode = "200", description = "Listado obtenido exitosamente")
	@GetMapping
	public ResponseEntity<List<EmployeeResponse>> getEmployees() {
		log.info("get All Employees");
		return ResponseEntity.ok(employeeMapper.toDto(findEmployeeUseCase.findAllEmployees()));
	}

	@Operation(summary = "Listar empleados paginados", description = "Devuelve una página de empleados según el número de página y tamaño solicitados.")
	@ApiResponse(responseCode = "200", description = "Página obtenida exitosamente")
	@GetMapping("/pagination")
	public ResponseEntity<PageResult<EmployeeResponse>> getEmployeesPages(@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size) {
		PageResult<Employee> result = findEmployeeUseCase.findAllEmployees(page, size);
		PageResult<EmployeeResponse> response = new PageResult<>(employeeMapper.toDto(result.content()), result.page(),
				result.size(), result.totalElements(), result.totalPages());
		return ResponseEntity.ok(response);
	}

	@Operation(summary = "Obtener empleado por ID", description = "Recupera el detalle completo de un empleado a partir de su identificador único.")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "Empleado encontrado"),
			@ApiResponse(responseCode = "404", description = "Empleado no encontrado") })
	@GetMapping("/{id}")
	public ResponseEntity<EmployeeResponse> getEmployee(@PathVariable long id) {
		return ResponseEntity.ok(employeeMapper.toDto(findEmployeeUseCase.findEmployee(id)));
	}

	@Operation(summary = "Registrar múltiples empleados", description = "Permite insertar uno o varios empleados en una misma petición.")
	@ApiResponses({ @ApiResponse(responseCode = "201", description = "Empleados creados exitosamente"),
			@ApiResponse(responseCode = "400", description = "Datos de entrada inválidos") })
	@PostMapping
	public ResponseEntity<Boolean> employees(@RequestBody List<@Valid EmployeeRequest> employeeRequests) {
		List<Employee> employees = employeeMapper.toDomains(employeeRequests);
		return ResponseEntity.status(HttpStatus.CREATED).body(createEmployeeUseCase.createEmployees(employees));
	}

	@Operation(summary = "Registrar un empleado", description = "Inserta un único empleado y devuelve sus datos con el ID generado.")
	@ApiResponses({ @ApiResponse(responseCode = "201", description = "Empleado creado exitosamente"),
			@ApiResponse(responseCode = "400", description = "Datos de entrada inválidos") })
	@PostMapping("/employee")
	public ResponseEntity<EmployeeResponse> employee(@RequestBody @Valid EmployeeRequest employeeRequest) {
		Employee employee = employeeMapper.toDomain(employeeRequest);
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(employeeMapper.toDto(createEmployeeUseCase.createEmployee(employee)));
	}

	@Operation(summary = "Actualizar empleado", description = "Actualiza todos o algunos de los campos de un empleado existente.")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "Empleado actualizado exitosamente"),
			@ApiResponse(responseCode = "400", description = "Datos de actualización inválidos"),
			@ApiResponse(responseCode = "404", description = "Empleado no encontrado") })
	@PutMapping("/{id}")
	public ResponseEntity<EmployeeResponse> updateEmployee(@PathVariable Long id,
			@RequestBody EmployeeRequest request) {
		Employee updated = updateEmployeeUseCase.updateEmployee(id, employeeMapper.toUpdateDomain(request));
		return ResponseEntity.ok(employeeMapper.toDto(updated));
	}

	@Operation(summary = "Eliminar empleado", description = "Elimina permanentemente un empleado por su ID.")
	@ApiResponses({ @ApiResponse(responseCode = "204", description = "Empleado eliminado exitosamente"),
			@ApiResponse(responseCode = "404", description = "Empleado no encontrado") })
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteEmployee(@PathVariable long id) {
		deleteEmployeeUseCase.deleteEmployee(id);
		return ResponseEntity.noContent().build();
	}

	@Operation(summary = "Buscar empleados por nombre", description = "Realiza una búsqueda parcial (LIKE) insensible a mayúsculas/minúsculas por el nombre del empleado.")
	@ApiResponse(responseCode = "200", description = "Búsqueda completada exitosamente")
	@GetMapping("/search")
	public ResponseEntity<List<EmployeeResponse>> getEmployees(@RequestParam("name") String name) {
		return ResponseEntity.ok(employeeMapper.toDto(findEmployeeUseCase.findEmployees(name)));
	}
}
