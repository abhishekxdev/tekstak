package com.organicproduct.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.EnableEurekaClient;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {
	"com.organicproduct.controller", 
	"com.organicproduct.service", 
	"com.organicproduct.exception"
})
@EnableEurekaClient
public class OrganicProductAppServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(OrganicProductAppServiceApplication.class, args);
	}
}