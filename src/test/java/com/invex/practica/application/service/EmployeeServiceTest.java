package com.invex.practica.application.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.invex.practica.application.port.out.EmployeeRepositoryPort;
import com.invex.practica.domain.exception.NameException;
import com.invex.practica.domain.exception.NotFoundEmployeeException;
import com.invex.practica.domain.model.Employee;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

	@Mock
	private EmployeeRepositoryPort employeeRepositoryPort;

	@InjectMocks
	private EmployeeService employeeService;

	private Employee sampleEmployee;

	@BeforeEach
	void setUp() {
		sampleEmployee = new Employee(1L, "Juan", "Carlos", "Ayuso", "Perez", 30, "M", LocalDate.of(1995, 5, 15),
				"Developer", LocalDateTime.now(), true);
	}

	@Test
	void findEmployeeWhenExistsReturnsEmployee() {
		when(employeeRepositoryPort.findEmployee(1L)).thenReturn(Optional.of(sampleEmployee));
		Employee result = employeeService.findEmployee(1L);
		assertNotNull(result);
		assertEquals("Juan", result.getName());
		verify(employeeRepositoryPort).findEmployee(1L);
	}

	@Test
	void findEmployeeWhenNotExistsThrowsNotFoundException() {
		when(employeeRepositoryPort.findEmployee(99L)).thenReturn(Optional.empty());
		assertThrows(NotFoundEmployeeException.class, () -> employeeService.findEmployee(99L));
	}

	@Test
	void createEmployeesWhenValidListReturnsTrue() {
		List<Employee> list = List.of(sampleEmployee);
		doNothing().when(employeeRepositoryPort).createEmployees(list);
		boolean result = employeeService.createEmployees(list);
		assertTrue(result);
		verify(employeeRepositoryPort, times(1)).createEmployees(list);
	}

	@Test
	void updateEmployeeWhenPartialFieldsUpdatesOnlyNonNullFields() {
		when(employeeRepositoryPort.findEmployee(1L)).thenReturn(Optional.of(sampleEmployee));
		when(employeeRepositoryPort.updateEmployee(any(Employee.class))).thenAnswer(inv -> inv.getArgument(0));
		Employee partialUpdate = new Employee(0L, null, null, null, null, 0, null, null, "Tech Lead", null, false);
		Employee updated = employeeService.updateEmployee(1L, partialUpdate);
		assertEquals("Juan", updated.getName());
		assertEquals("Tech Lead", updated.getJob());
	}

	@Test
	void domainValidationWhenNameIsEmptyThrowsNameException() {
		LocalDate birthDate = LocalDate.of(1995, 5, 15);
		assertThrows(NameException.class,
				() -> new Employee("", "Carlos", "Ayuso", "Perez", "M", birthDate, "Developer"));
	}
}