package com.dishita.smartpay.gateway;

import com.dishita.smartpay.model.PaymentRequest;
import com.dishita.smartpay.model.PaymentResponse;

public interface PaymentGateway {

    PaymentResponse processPayment(PaymentRequest request);

    String getGatewayName();

}