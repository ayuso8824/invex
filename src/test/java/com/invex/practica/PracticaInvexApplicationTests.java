package com.invex.practica;

import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.invex.practica.domain.exception.LastNameException;
import com.invex.practica.domain.model.Employee;

@SpringBootTest
class PracticaInvexApplicationTests {

	@Test
	void contextLoads() {
		LocalDate birthDate = LocalDate.of(1995, 5, 15);
		assertThrows(LastNameException.class,
				() -> new Employee("Juan", "Carlos", "", "Perez", "M", birthDate, "Developer"));
	}

}
