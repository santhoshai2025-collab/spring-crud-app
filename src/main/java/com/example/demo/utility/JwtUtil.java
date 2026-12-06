package com.example.demo.utility;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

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
	
	
	public String extractUsername(String token) {

	    return Jwts.parser()
	            .verifyWith(
	                Keys.hmacShaKeyFor(
	                    SECRET_KEY.getBytes()
	                )
	            )
	            .build()
	            .parseSignedClaims(token)
	            .getPayload()
	            .getSubject();
	}
}