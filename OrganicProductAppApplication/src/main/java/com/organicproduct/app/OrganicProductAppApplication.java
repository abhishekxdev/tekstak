package com.organicproduct.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"com.organicproduct.controller", "com.organicproduct.proxy"})
@EnableFeignClients(basePackages = "com.organicproduct.proxy")
public class OrganicProductAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(OrganicProductAppApplication.class, args);
	}
}