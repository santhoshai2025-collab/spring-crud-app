package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.AppUser;
import com.example.demo.utility.JwtUtil;

@RestController
@RequestMapping("/auth")
public class AuthController {

	
	@Autowired JwtUtil jwtUtil;
	
	@PostMapping("/login")
	public String login(@RequestBody AppUser appUser) {

	    return jwtUtil.generateToken(
	            appUser.getUsername()
	    ); // check this tomoro why we using username to generate the token
	}
}
