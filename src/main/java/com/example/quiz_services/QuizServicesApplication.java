package com.example.quiz_services;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients(basePackages = "com.example.quiz_services.feign")
public class QuizServicesApplication {
	public static void main(String[] args) {
		SpringApplication.run(QuizServicesApplication.class, args);
	}
}
