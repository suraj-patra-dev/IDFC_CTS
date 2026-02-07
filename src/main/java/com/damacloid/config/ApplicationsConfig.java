package com.damacloid.config;

import com.damacloid.model.ApplicationDetail;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.Map;

@Data
@ConfigurationProperties(prefix = "apps")
public class ApplicationsConfig {

    private Map<String, ApplicationDetail> applications;
}
