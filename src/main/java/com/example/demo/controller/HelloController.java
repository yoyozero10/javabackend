package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello World từ Spring Boot!";
    }

    @GetMapping("/")
    public String home() {
        return "Chào mừng đến với Spring Boot Application!";
    }
}
