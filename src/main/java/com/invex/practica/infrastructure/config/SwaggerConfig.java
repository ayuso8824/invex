package com.invex.practica.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class SwaggerConfig {

	@Bean
	OpenAPI customOpenAPI() {
		return new OpenAPI().info(new Info().title("Employee Management API - Práctica Invex").version("1.0.0")
				.description("Microservicio REST para la gestión de empleados construido con Arquitectura Hexagonal.")
				.contact(new Contact().name("Juan Carlos Ayuso").email("ayuso2104@gmail.com")));
	}
}
