package com.example.demo.filter;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.example.demo.service.CustomUserDetailsService;
import com.example.demo.utility.JwtUtil;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

//Basically Request Hit the Filter first then controller

@Component
public class JwtFilter extends OncePerRequestFilter {

	@Autowired
	JwtUtil jwtUtil;

	@Autowired
	@Lazy 
	// adding Lazy annotaton due to circular dependency issue ,Don't create CustomUserDetailsService immediately.
	//Create it only when the filter actually uses it.
	private CustomUserDetailsService customUserDetailsService;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {

		String authHeader = request.getHeader("Authorization");

		System.out.println(authHeader);

		if (authHeader != null && authHeader.startsWith("Bearer ")) {

			String token = authHeader.substring(7);

			String username = jwtUtil.extractUsername(token);

			UserDetails userDetails = customUserDetailsService.loadUserByUsername(username);

			UsernamePasswordAuthenticationToken authToken =
			        new UsernamePasswordAuthenticationToken(
			                userDetails,
			                null,
			                userDetails.getAuthorities());

			SecurityContextHolder
			        .getContext()
			        .setAuthentication(authToken);//) stores the authenticated user and authorities in Spring Security's Security Context.
			
			System.out.println(userDetails.getUsername());

			System.out.println(username);
		}
		System.out.println("JWT Filter Called : " + request.getRequestURI()); // this will print the endpoint that we
																				// hit from client

		filterChain.doFilter(request, response);
	}

}
