package com.exemple.ProjetCyber;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class ProjetcyberApplication {

     //private static final String GITHUB_TOKEN = "ghp_123444567890abcdef1234567890abcdef1234";

    public static void main(String[] args) {
        SpringApplication.run(ProjetcyberApplication.class, args);
    }

    @GetMapping("/")
    public String hello() {
        return "Aslema From Projet Cyber 14/6/26";
    }

}
