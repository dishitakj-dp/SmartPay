package com.dishita.smartpay.service;

import com.dishita.smartpay.gateway.PaymentGateway;
import com.dishita.smartpay.model.PaymentRequest;
import com.dishita.smartpay.model.PaymentResponse;
import com.dishita.smartpay.model.Transaction;
import com.dishita.smartpay.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import com.dishita.smartpay.circuitbreaker.CircuitBreaker;

import java.time.LocalDateTime;

@Service
public class PaymentService {

    private final RoutingEngine routingEngine;
    private final TransactionRepository transactionRepository;
    private final MetricsService metricsService;
    private final CircuitBreaker circuitBreaker;

    public PaymentService(
            RoutingEngine routingEngine,
            TransactionRepository transactionRepository,
            MetricsService metricsService,
            CircuitBreaker circuitBreaker
    ) {
        this.routingEngine = routingEngine;
        this.transactionRepository = transactionRepository;
        this.metricsService = metricsService;
        this.circuitBreaker = circuitBreaker;
    }

    public PaymentResponse processPayment(PaymentRequest request) {

        PaymentGateway gateway = routingEngine.chooseGateway();
        if (!circuitBreaker.allowRequest(gateway.getGatewayName())) {
            throw new RuntimeException("Gateway is temporarily unavailable");
        }

        PaymentResponse response;

        try {

            response = gateway.processPayment(request);

            circuitBreaker.recordSuccess(gateway.getGatewayName());

        } catch (Exception e) {

            circuitBreaker.recordFailure(gateway.getGatewayName());

            metricsService
                    .getMetrics(gateway.getGatewayName())
                    .recordFailure(35);

            throw e;
        }
        metricsService
                .getMetrics(gateway.getGatewayName())
                .recordSuccess(35);
        Transaction transaction = new Transaction(
                request.transactionId(),
                request.customerId(),
                request.merchantId(),
                request.amount(),
                request.currency(),
                response.gateway(),
                response.status(),
                LocalDateTime.now()
        );

        transactionRepository.save(transaction);

        return response;
    }
}