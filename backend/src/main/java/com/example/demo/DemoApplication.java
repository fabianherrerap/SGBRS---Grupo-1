package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        // Fuerza a Spring Boot a usar tu archivo application-local.properties
        System.setProperty("spring.profiles.active", "local"); 
        
        SpringApplication.run(DemoApplication.class, args);
    }
}
