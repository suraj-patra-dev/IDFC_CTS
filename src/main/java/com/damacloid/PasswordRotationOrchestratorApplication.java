package com.damacloid;

import com.damacloid.config.ApplicationsConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@ConfigurationPropertiesScan("com.damacloid")
@EnableConfigurationProperties(ApplicationsConfig.class)
public class PasswordRotationOrchestratorApplication {

    public static void main(String[] args) {
        SpringApplication.run(PasswordRotationOrchestratorApplication.class, args);
    }
}