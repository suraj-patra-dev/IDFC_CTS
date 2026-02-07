package com.damacloid.config;

import com.damacloid.model.ServiceNode;
import lombok.Data;
import java.util.List;
import java.util.Map;

@Data
public class EnvironmentConfig {

    private String name;
    private Map<String, List<ServiceNode>> services;
}

