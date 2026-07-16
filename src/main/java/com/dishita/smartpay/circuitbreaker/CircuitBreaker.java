package com.dishita.smartpay.circuitbreaker;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class CircuitBreaker {

    private final Map<String, Integer> failures = new HashMap<>();

    private final int FAILURE_THRESHOLD = 3;

    public boolean allowRequest(String gateway) {
        return failures.getOrDefault(gateway, 0) < FAILURE_THRESHOLD;
    }

    public void recordFailure(String gateway) {
        failures.put(gateway,
                failures.getOrDefault(gateway, 0) + 1);
    }

    public void recordSuccess(String gateway) {
        failures.put(gateway, 0);
    }
}