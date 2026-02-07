package com.damacloid.model;

import lombok.Data;

@Data
public class RotateRequest {

    private String app;        // CTS
    private String env;        // UAT
    private String service;    // inward-app
    private String newPassword;
}

