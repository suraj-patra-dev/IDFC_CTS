package com.damacloid.model;

import lombok.Data;

@Data
public class ServiceNode {
    private String type;
    private String ip;
    private String agentApiPath;
}

