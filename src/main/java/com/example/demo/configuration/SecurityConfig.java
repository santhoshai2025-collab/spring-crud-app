package com.example.demo.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

		http.csrf(csrf -> csrf.disable())
//            .authorizeHttpRequests(auth -> auth
//                .anyRequest().authenticated()
//                )
				.authorizeHttpRequests(auth -> auth

						.requestMatchers(HttpMethod.GET, "/api/v1/**").hasAnyRole("USER", "ADMIN")

						.requestMatchers(HttpMethod.POST, "/api/v1/**").hasRole("ADMIN")

						.requestMatchers(HttpMethod.PUT, "/api/v1/**").hasRole("ADMIN")

						.requestMatchers(HttpMethod.DELETE, "/api/v1/**").hasRole("ADMIN")

						.anyRequest().authenticated())
				.httpBasic(Customizer.withDefaults());

		return http.build();
	}

	/*
	 * Note:  if the UserDetailsService added then Spring Security will
	 * ignore the following:
	 * spring.security.user.name=${SEC_USER} 
	 * spring.security.user.password=${SEC_PWD}
	 */	
	
//	@Bean
//	public UserDetailsService userDetailsService() {
//
//		UserDetails user = User.builder().username("user").password("{noop}user123").roles("USER").build();
//
//		UserDetails admin = User.builder().username("admin").password("{noop}admin123").roles("ADMIN").build();
//
//		return new InMemoryUserDetailsManager(user, admin); // InMemoryUserDetailsManager is like a db like h2 to store user , swittch to postgress
//	}
}