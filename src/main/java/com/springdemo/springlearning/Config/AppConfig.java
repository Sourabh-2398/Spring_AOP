package com.springdemo.springlearning.Config;

import jakarta.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Value("${username}")
    private String username;

    @Value("${password}")
    private String password;

    @PostConstruct
    public void printConfig() {
        System.out.println("Loaded Config: username=" + username + ", password=" + password);
    }
}
