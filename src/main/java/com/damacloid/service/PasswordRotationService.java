package com.damacloid.service;

import com.damacloid.config.ApplicationsConfig;
import com.damacloid.model.ApplicationDetail;
import com.damacloid.model.RotateRequest;
import com.damacloid.model.ServiceNode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
public class PasswordRotationService {

    private final ApplicationsConfig config;
    private final RoundRobinSelector selector;
    private final WebClient webClient;

    public PasswordRotationService(ApplicationsConfig config,
                                   RoundRobinSelector selector) {
        this.config = config;
        this.selector = selector;
        this.webClient = WebClient.create();
    }

    public Object rotatePassword(RotateRequest request) {

        // 1. Get application config
        ApplicationDetail appDetail =
                config.getApplications().get(request.getApp());

        if (appDetail == null) {
            throw new RuntimeException("Application not found: " + request.getApp());
        }

        // 2. Find correct environment
        var envConfig = appDetail.getEnv().stream()
                .filter(e -> e.getName().equalsIgnoreCase(request.getEnv()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Environment not found: " + request.getEnv()));

        // 3. Find service nodes
        List<ServiceNode> nodes =
                envConfig.getServices().get(request.getService());

        if (nodes == null || nodes.isEmpty()) {
            throw new RuntimeException("Service not found: " + request.getService());
        }

        // 4. Pick server using Round Robin
        ServiceNode selectedNode = selector.pickNode(nodes);

        System.out.println("Calling Agent Node: " + selectedNode.getIp());

        // 5. Call Agent API
        return webClient.post()
                .uri(selectedNode.getAgentApiPath())
                .bodyValue(request)
                .retrieve()
                .bodyToMono(Object.class)
                .block(); // blocking for now (later streaming)
    }
}

