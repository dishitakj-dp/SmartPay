package com.dishita.smartpay.service;

import com.dishita.smartpay.model.GatewayMetrics;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class MetricsService {

    private final Map<String, GatewayMetrics> metrics = new HashMap<>();

    public GatewayMetrics getMetrics(String gateway){

        return metrics.computeIfAbsent(
                gateway,
                GatewayMetrics::new
        );

    }

    public Map<String, GatewayMetrics> getAllMetrics(){

        return metrics;

    }

}