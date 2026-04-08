package com.example.edu.ev1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Ev1Application {

	public static void main(String[] args) {
		SpringApplication.run(Ev1Application.class, args);
		System.out.println("Microservicio iniciado en el puerto 8085");
		System.out.println("http://localhost:8085/api/v1/tareas");
	}

}
