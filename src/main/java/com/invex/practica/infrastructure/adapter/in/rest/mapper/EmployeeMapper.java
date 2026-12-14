package com.invex.practica.infrastructure.adapter.in.rest.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Named;

import com.invex.practica.domain.model.Employee;
import com.invex.practica.infrastructure.adapter.in.rest.dto.EmployeeRequest;
import com.invex.practica.infrastructure.adapter.in.rest.dto.EmployeeResponse;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {

	EmployeeResponse toDto(Employee employee);

	List<EmployeeResponse> toDto(List<Employee> employees);

	List<Employee> toDomains(List<EmployeeRequest> employees);

	default Employee toDomain(EmployeeRequest req) {
		if (req == null)
			return null;
		return new Employee(req.getName(), req.getMiddleName(), req.getLastName(), req.getMotherLastName(),
				req.getSex(), req.getBirthDate(), req.getJob());
	}

	@Named("updateMapping")
	default Employee toUpdateDomain(EmployeeRequest req) {
		if (req == null)
			return null;
		return new Employee(0L, req.getName(), req.getMiddleName(), req.getLastName(), req.getMotherLastName(), 0,
				req.getSex(), req.getBirthDate(), req.getJob(), null, false);
	}
}
