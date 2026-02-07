package com.damacloid.controller;

import com.damacloid.model.RotateRequest;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/agent")
public class DummyAgentController {

    @PostMapping("/rotate")
    public Map<String, Object> rotate(@RequestBody RotateRequest request) {

        System.out.println("Agent Received Password Rotation Request");

        return Map.of(
                "nodeStatus", "OK",
                "service", request.getService(),
                "newPassword", request.getNewPassword(),
                "logs", new String[]{
                        "Stopping service...",
                        "Updating password in file...",
                        "Restarting service...",
                        "Rotation Completed Successfully "
                }
        );
    }
}

