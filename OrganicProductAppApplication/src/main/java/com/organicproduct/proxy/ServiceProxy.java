package com.organicproduct.proxy;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "ProductGreeting")
public interface ServiceProxy {
	
	@GetMapping("/welcome")
	public String greeting();
}