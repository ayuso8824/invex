package com.invex.practica.infrastructure.adapter.in.rest.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.invex.practica.application.port.in.CreateEmployeeUseCase;
import com.invex.practica.application.port.in.DeleteEmployeeUseCase;
import com.invex.practica.application.port.in.FindEmployeeUseCase;
import com.invex.practica.application.port.in.UpdateEmployeeUseCase;
import com.invex.practica.domain.exception.NotFoundEmployeeException;
import com.invex.practica.domain.model.Employee;
import com.invex.practica.infrastructure.adapter.in.rest.dto.EmployeeRequest;
import com.invex.practica.infrastructure.adapter.in.rest.dto.EmployeeResponse;
import com.invex.practica.infrastructure.adapter.in.rest.exception.GlobalExceptionHandler;
import com.invex.practica.infrastructure.adapter.in.rest.mapper.EmployeeMapper;

@WebMvcTest(EmployeeController.class)
@Import(GlobalExceptionHandler.class)
class EmployeeControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private CreateEmployeeUseCase createEmployeeUseCase;

	@MockitoBean
	private UpdateEmployeeUseCase updateEmployeeUseCase;

	@MockitoBean
	private FindEmployeeUseCase findEmployeeUseCase;

	@MockitoBean
	private DeleteEmployeeUseCase deleteEmployeeUseCase;

	@MockitoBean
	private EmployeeMapper employeeMapper;

	private ObjectMapper objectMapper;
	private Employee sampleDomain;
	private EmployeeResponse sampleResponse;
	private EmployeeRequest sampleRequest;

	@BeforeEach
	void setUp() {
		objectMapper = new ObjectMapper();
		objectMapper.registerModule(new JavaTimeModule());

		sampleDomain = new Employee(1L, "Juan", "Carlos", "Ayuso", "Perez", 30, "M", LocalDate.of(1995, 5, 15),
				"Developer", LocalDateTime.now(), true);

		sampleResponse = new EmployeeResponse();
		sampleResponse.setId(1L);
		sampleResponse.setName("Juan");
		sampleResponse.setLastName("Ayuso");
		sampleResponse.setJob("Developer");

		sampleRequest = new EmployeeRequest();
		sampleRequest.setName("Juan");
		sampleRequest.setMiddleName("Carlos");
		sampleRequest.setLastName("Ayuso");
		sampleRequest.setMotherLastName("Perez");
		sampleRequest.setSex("M");
		sampleRequest.setBirthDate(LocalDate.of(1995, 5, 15));
		sampleRequest.setJob("Developer");
	}

	@Test
	void getEmployeesReturns200AndList() throws Exception {
		when(findEmployeeUseCase.findAllEmployees()).thenReturn(List.of(sampleDomain));
		when(employeeMapper.toDto(anyList())).thenReturn(List.of(sampleResponse));
		mockMvc.perform(get("/employees")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").value(1L))
				.andExpect(jsonPath("$[0].name").value("Juan"));
	}

	@Test
	void getEmployeeWhenExistsReturns200() throws Exception {
		when(findEmployeeUseCase.findEmployee(1L)).thenReturn(sampleDomain);
		when(employeeMapper.toDto(any(Employee.class))).thenReturn(sampleResponse);
		mockMvc.perform(get("/employees/1")).andExpect(status().isOk()).andExpect(jsonPath("$.name").value("Juan"));
	}

	@Test
	void getEmployeeWhenNotExistsReturns404() throws Exception {
		when(findEmployeeUseCase.findEmployee(99L)).thenThrow(new NotFoundEmployeeException());
		mockMvc.perform(get("/employees/99")).andExpect(status().isNotFound());
	}

	@Test
	void createEmployeesWhenValidReturns201() throws Exception {
		when(employeeMapper.toDomains(anyList())).thenReturn(List.of(sampleDomain));
		when(createEmployeeUseCase.createEmployees(anyList())).thenReturn(true);
		mockMvc.perform(post("/employees").contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(List.of(sampleRequest)))).andExpect(status().isCreated())
				.andExpect(content().string("true"));
	}

	@Test
	void createEmployeeWhenNameIsBlankReturns400() throws Exception {
		sampleRequest.setName("");
		mockMvc.perform(post("/employees/employee").contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(sampleRequest))).andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.name").exists());
	}

	@Test
	void updateEmployeeWhenValidReturns200() throws Exception {
		when(employeeMapper.toUpdateDomain(any(EmployeeRequest.class))).thenReturn(sampleDomain);
		when(updateEmployeeUseCase.updateEmployee(eq(1L), any(Employee.class))).thenReturn(sampleDomain);
		when(employeeMapper.toDto(any(Employee.class))).thenReturn(sampleResponse);
		mockMvc.perform(put("/employees/1").contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(sampleRequest))).andExpect(status().isOk())
				.andExpect(jsonPath("$.id").value(1L));
	}

	@Test
	void deleteEmployeeWhenExistsReturns204() throws Exception {
		when(deleteEmployeeUseCase.deleteEmployee(1L)).thenReturn(true);
		mockMvc.perform(delete("/employees/1")).andExpect(status().isNoContent());
	}

	@Test
	void searchEmployeesReturns200AndMatches() throws Exception {
		when(findEmployeeUseCase.findEmployees("Juan")).thenReturn(List.of(sampleDomain));
		when(employeeMapper.toDto(anyList())).thenReturn(List.of(sampleResponse));
		mockMvc.perform(get("/employees/search").param("name", "Juan")).andExpect(status().isOk())
				.andExpect(jsonPath("$[0].name").value("Juan"));
	}
}
