package com.example.demo.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

	@GetMapping("/")
	public String home(Authentication authentication) {

		OAuth2AuthenticationToken token =
	            (OAuth2AuthenticationToken) authentication;

	    System.out.println(
	            token.getPrincipal().getAttributes()
	    );

	    return "OAuth Login Successful";
	}
}
