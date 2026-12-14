package com.invex.practica.infrastructure.adapter.in.rest.filter;

import java.io.IOException;
import java.util.Collections;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class RequestHeaderLoggingFilter extends OncePerRequestFilter {

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		String headers = Collections.list(request.getHeaderNames()).stream().map(headerName -> {
			String value = headerName.equalsIgnoreCase("Authorization") ? "Bearer ***" : request.getHeader(headerName);
			return headerName + ": " + value;
		}).collect(Collectors.joining(", "));
		log.info("Incoming Request [{} {}] -> Headers: [{}]", request.getMethod(), request.getRequestURI(), headers);
		filterChain.doFilter(request, response);
	}
}
