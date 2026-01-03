package com.example.Point.of.sale.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class HelloController {

    private final String appName = System.getenv().getOrDefault("APP_NAME", "Point-of-sale");
    private final String version = System.getenv().getOrDefault("APP_VERSION", "dev");

    @GetMapping
    public String hello() {
        return "Hello from " + appName + " (version " + version + ")";
    }

    @GetMapping("/user")
    public String getUsers() {
        return "Users";
    }

    @GetMapping("/presentation")
    public String getPresentation() {
        return "presentation";
    }

    @GetMapping("/health")
    public String health() {
        return "OK";
    }
}
