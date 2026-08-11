package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(DemoApplication.class, args);
		Laptop lap = context.getBean(Laptop.class);
		Desktop desk = context.getBean(Desktop.class);
		lap.compile();
		desk.compile();
		Dev dev = context.getBean(Dev.class);
		dev.build();

	}

}
