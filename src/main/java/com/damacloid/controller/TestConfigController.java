package com.damacloid.controller;

import com.damacloid.config.ApplicationsConfig;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestConfigController {

    private final ApplicationsConfig config;

    public TestConfigController(ApplicationsConfig config) {
        this.config = config;
    }

    @GetMapping("/apps")
    public Object apps() {
        return config.getApplications();
    }
}
