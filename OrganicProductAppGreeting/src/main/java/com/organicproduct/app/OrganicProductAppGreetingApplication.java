package com.organicproduct.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.EnableEurekaClient;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"com.organicproduct.controller"})
@EnableEurekaClient
public class OrganicProductAppGreetingApplication {

	public static void main(String[] args) {
		SpringApplication.run(OrganicProductAppGreetingApplication.class, args);
	}
}