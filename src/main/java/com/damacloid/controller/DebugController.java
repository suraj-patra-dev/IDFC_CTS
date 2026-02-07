package com.damacloid.controller;

import org.springframework.context.ApplicationContext;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DebugController {

    private final ApplicationContext context;

    public DebugController(ApplicationContext context) {
        this.context = context;
    }

    @GetMapping("/beans")
    public String beans() {
        return String.join("\n", context.getBeanDefinitionNames());
    }
}

