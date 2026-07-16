package com.dishita.smartpay.controller;

import com.dishita.smartpay.model.GatewayMetrics;
import com.dishita.smartpay.service.MetricsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class MetricsController {

    private final MetricsService metricsService;

    public MetricsController(MetricsService metricsService) {
        this.metricsService = metricsService;
    }

    @GetMapping("/metrics")
    public Map<String, GatewayMetrics> getMetrics() {
        return metricsService.getAllMetrics();
    }
}