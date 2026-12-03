package com.example.demo.utility;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;

@Component
public class JwtUtil {
	
	private final String SECRET_KEY =
	        "mysecretkeymysecretkeymysecretkeymysecretkey";
	
	public String generateToken(String username) {
	    return Jwts.builder()
	            .subject(username)
	            .signWith(Keys.hmacShaKeyFor(
	                    SECRET_KEY.getBytes()))
	            .compact();
	}
	
}