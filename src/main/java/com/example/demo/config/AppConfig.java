package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
public class AppConfig {

    @Bean
    @Profile("dev")
    public String devMessage() {
        return "Development Mode Active!";
    }

    @Bean
    @Profile("prod")
    public String prodMessage() {
        return "Production Mode Active!";
    }

    @Bean
    @Profile("dev")
    public String nonProdMessage() {
        return "Non-Production Environment";
    }
}