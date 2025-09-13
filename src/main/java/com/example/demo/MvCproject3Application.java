package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class MvCproject3Application {

	public static void main(String[] args) {
		ApplicationContext context= SpringApplication.run(MvCproject3Application.class, args);
		context.getBean(ProductOperation.class);
	}

}
