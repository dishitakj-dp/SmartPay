package com.dishita.smartpay.service;
import com.dishita.smartpay.circuitbreaker.CircuitBreaker;
import com.dishita.smartpay.gateway.PaymentGateway;
import com.dishita.smartpay.model.GatewayMetrics;
import org.springframework.stereotype.Service;


import java.util.Comparator;
import java.util.List;

@Service
public class RoutingEngine {

    private final List<PaymentGateway> gateways;
    private final MetricsService metricsService;
    private final CircuitBreaker circuitBreaker;

    public RoutingEngine(List<PaymentGateway> gateways,
                         MetricsService metricsService,
                         CircuitBreaker circuitBreaker) {

        this.gateways = gateways;
        this.metricsService = metricsService;
        this.circuitBreaker = circuitBreaker;
    }

    public PaymentGateway chooseGateway() {

        return gateways.stream()

                .filter(gateway ->
                        circuitBreaker.allowRequest(gateway.getGatewayName()))

                .max(Comparator.comparingDouble(this::calculateScore))

                .orElseThrow(() ->
                        new RuntimeException("No healthy gateways available"));

    }

    private double calculateScore(PaymentGateway gateway) {

        GatewayMetrics metrics =
                metricsService.getMetrics(gateway.getGatewayName());

        return metrics.getSuccessRate()
                - metrics.getAverageLatency() * 0.2;

    }

}