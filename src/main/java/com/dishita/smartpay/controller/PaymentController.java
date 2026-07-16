package com.dishita.smartpay.controller;

import com.dishita.smartpay.model.PaymentRequest;
import com.dishita.smartpay.model.PaymentResponse;
import com.dishita.smartpay.service.PaymentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping
    public PaymentResponse processPayment(@RequestBody PaymentRequest request) {

        return paymentService.processPayment(request);

    }

}