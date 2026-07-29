package com.example.oniapi;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ApiController {

    @GetMapping("/hello")
    public String sayHello() {
        return "Hello World! Spring Boot API is running.";
    }

    @GetMapping("/bye")
    public String sayBye() {
        return "Goodbye World! Spring Boot API is running.";
    }

    // @GetMapping("/employes")
    // public String getEmployees() {
    //     return "List of employees.";
    // }
}
