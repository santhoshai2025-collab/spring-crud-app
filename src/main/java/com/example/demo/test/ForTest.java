package com.example.demo.test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.demo.utility.JwtUtil;

import jakarta.annotation.PostConstruct;

@Component
public class ForTest {

	@Autowired
	private JwtUtil jwtUtil;

	@PostConstruct
	public void testJwt() {

		System.out.println(jwtUtil.generateToken("admin"));
	}
}