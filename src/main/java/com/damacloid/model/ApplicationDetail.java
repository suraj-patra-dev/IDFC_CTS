package com.damacloid.model;

import com.damacloid.config.EnvironmentConfig;
import lombok.Data;
import java.util.List;

@Data
public class ApplicationDetail {

    private List<EnvironmentConfig> env;
}

