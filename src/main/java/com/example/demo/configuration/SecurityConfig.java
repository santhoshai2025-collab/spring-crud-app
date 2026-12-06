package com.example.demo.configuration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.example.demo.filter.JwtFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	@Autowired
	JwtFilter jwtFilter;

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

		http.csrf(csrf -> csrf.disable()).authorizeHttpRequests(auth -> auth.requestMatchers("/auth/login").permitAll()

				.requestMatchers(HttpMethod.GET, "/api/v1/**").hasAnyRole("USER", "ADMIN")

				.requestMatchers(HttpMethod.POST, "/api/v1/**").hasRole("ADMIN")

				.requestMatchers(HttpMethod.PUT, "/api/v1/**").hasRole("ADMIN")

				.requestMatchers(HttpMethod.DELETE, "/api/v1/**").hasRole("ADMIN")

				.anyRequest().authenticated()).addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
//				.httpBasic(Customizer.withDefaults()); // shifted to jwt from basic auth hence its not needed

		return http.build();
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder(); //BCrypt uses a Salt - each time generate different hash for same pwd - does not matter what hash we save in db, still it can work with the newly generate one
	}

	/*
	 * Note: if the UserDetailsService added then Spring Security will ignore the
	 * following: spring.security.user.name=${SEC_USER}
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