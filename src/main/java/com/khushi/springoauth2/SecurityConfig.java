package com.khushi.springoauth2;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		// I don't want to bypass security, I want to restrict it
		http
			.authorizeHttpRequests(auth -> auth.anyRequest().authenticated())
			// With restriction I also want to permit to login using google
			.oauth2Login(Customizer.withDefaults());
		
		return http.build();
	}
}
