package com.example.soapdemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SoapSpringBootDemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(SoapSpringBootDemoApplication.class, args);
        System.out.println("=========================================");
        System.out.println("SOAP Spring Boot Application Started!");
        System.out.println("=========================================");
        System.out.println("REST API Endpoints:");
        System.out.println("  • GET  http://localhost:8080/api/employees");
        System.out.println("  • GET  http://localhost:8080/api/employees/{id}");
        System.out.println("  • POST http://localhost:8080/api/employees");
        System.out.println("  • PUT  http://localhost:8080/api/employees/{id}");
        System.out.println("  • DELETE http://localhost:8080/api/employees/{id}");
        System.out.println();
        System.out.println("SOAP Web Service:");
        System.out.println("  • WSDL: http://localhost:8080/ws/employees.wsdl");
        System.out.println("  • Endpoint: http://localhost:8080/ws");
        System.out.println();
        System.out.println("Frontend:");
        System.out.println("  • http://localhost:8080/index.html");
        System.out.println("=========================================");
    }
}