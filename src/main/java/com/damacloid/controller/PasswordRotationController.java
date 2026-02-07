package com.damacloid.controller;

import com.damacloid.model.RotateRequest;
import com.damacloid.model.RotateResponse;
import com.damacloid.service.PasswordRotationService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class PasswordRotationController {

    private final PasswordRotationService rotationService;

    public PasswordRotationController(PasswordRotationService rotationService) {
        this.rotationService = rotationService;
    }

    @PostMapping("/rotate")
    public RotateResponse rotate(@RequestBody RotateRequest request) {

        Object agentResult = rotationService.rotatePassword(request);

        return new RotateResponse(
                "SUCCESS",
                "Password rotation triggered successfully",
                agentResult
        );
    }
}

