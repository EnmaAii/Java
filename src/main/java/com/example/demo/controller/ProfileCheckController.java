package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Arrays;

@RestController
public class ProfileCheckController {

    @Autowired
    private Environment environment;

    @GetMapping("/profile-info")
    public String getProfileInfo() {
        String[] activeProfiles = environment.getActiveProfiles();
        String[] defaultProfiles = environment.getDefaultProfiles();

        return String.format(
                "Active Profiles: %s | Default Profiles: %s | Port: %s",
                Arrays.toString(activeProfiles),
                Arrays.toString(defaultProfiles),
                environment.getProperty("server.port")
        );
    }

    @GetMapping("/db-info")
    public String getDbInfo() {
        return String.format(
                "DB URL: %s | Username: %s | H2 Console: %s",
                environment.getProperty("spring.datasource.url"),
                environment.getProperty("spring.datasource.username"),
                environment.getProperty("spring.h2.console.enabled")
        );
    }
}