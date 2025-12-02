package com.example.todolist.config;

import java.util.Optional;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;

@Configuration
@EnableJpaAuditing
@RequiredArgsConstructor
public class TodolistAuditorAware implements AuditorAware<String> {

	private final HttpSession session;

	@Override
	public Optional<String> getCurrentAuditor() {

		Integer accountId = (Integer) session.getAttribute("accountId");
		if (accountId == null) {
			return null;
		} else {
			return Optional.ofNullable("" + accountId);
		}
	}
}
