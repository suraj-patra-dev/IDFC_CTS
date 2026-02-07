package com.damacloid.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RotateResponse {

    private String status;
    private String message;
    private Object agentResult;
}

