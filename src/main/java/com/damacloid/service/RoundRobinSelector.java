package com.damacloid.service;

import com.damacloid.model.ServiceNode;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Component
public class RoundRobinSelector {

    private final AtomicInteger counter = new AtomicInteger(0);

    public ServiceNode pickNode(List<ServiceNode> nodes) {

        if (nodes == null || nodes.isEmpty()) {
            throw new RuntimeException("No server nodes found!");
        }

        int index = counter.getAndIncrement() % nodes.size();
        return nodes.get(index);
    }
}

