package com.klu.fullstack;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.klu.fullstack")
public class FullStackApplication {
    public static void main(String[] args) {
        SpringApplication.run(FullStackApplication.class, args);
    }
}