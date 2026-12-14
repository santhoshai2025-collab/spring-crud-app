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

//If somebody asks:
//What is inside a JWT?

//You can say:

//A JWT consists of three parts: Header, Payload and Signature. 
//The Header contains information about the signing algorithm, the Payload contains user-related claims such as username, 
//and the Signature is generated using the Header, Payload and a secret key. 
//The secret key is not stored inside the token; it is only used to generate and verify the signature.


//In OAuth2/OpenID Connect with Microsoft Entra ID, the user's password is never sent to my Spring Boot application. 
//The user is redirected to the Microsoft login page, where Microsoft Entra ID validates the credentials. 
//After successful authentication, Microsoft issues a token, and my application trusts the token instead of validating the password itself.


//If asked:

//How does Spring Boot trust a Microsoft Entra ID token?

//A very strong answer is:
//Microsoft Entra ID signs the token using its private key. Spring Security validates the token signature using Microsoft's public key.
//If the signature is valid, the application knows the token was issued by Microsoft and has not been tampered with.