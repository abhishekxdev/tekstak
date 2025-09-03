package com.organicproduct.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.organicproduct.proxy.ServiceProxy;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@RestController
public class ApplicationController {

	@Autowired
	private ServiceProxy serviceProxy;
	
	@GetMapping("/info")
	@CircuitBreaker(name = "greeting-service", fallbackMethod = "fallback")
	public String retrieveInfo() {
		return serviceProxy.greeting();
	}
	
	public String fallback(Exception e) {
		return "Sorry Service is unavailable";
	}
}