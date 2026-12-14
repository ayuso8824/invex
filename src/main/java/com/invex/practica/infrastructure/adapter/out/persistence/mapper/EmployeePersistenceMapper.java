package com.invex.practica.infrastructure.adapter.out.persistence.mapper;

import java.util.List;

import org.mapstruct.Mapper;

import com.invex.practica.domain.model.Employee;
import com.invex.practica.infrastructure.adapter.out.persistence.entity.EmployeeEntity;

@Mapper(componentModel = "spring")
public interface EmployeePersistenceMapper {

	List<EmployeeEntity> toEntities(List<Employee> employees);

	EmployeeEntity toEntity(Employee employee);

	default Employee toDomain(EmployeeEntity entity) {
		if (entity == null)
			return null;
		return new Employee(entity.getId(), entity.getName(), entity.getMiddleName(), entity.getLastName(),
				entity.getMotherLastName(), entity.getAge(), entity.getSex(), entity.getBirthDate(), entity.getJob(),
				entity.getDateTime(), entity.isState());
	}

	List<Employee> toDomains(List<EmployeeEntity> all);
}
