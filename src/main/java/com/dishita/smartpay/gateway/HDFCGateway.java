package com.dishita.smartpay.gateway;

import com.dishita.smartpay.model.PaymentRequest;
import com.dishita.smartpay.model.PaymentResponse;
import org.springframework.stereotype.Component;

@Component
public class HDFCGateway implements PaymentGateway {

    @Override
    public PaymentResponse processPayment(PaymentRequest request) {
        if(request.amount().doubleValue() > 10000){
            throw new RuntimeException("HDFC Server Down");
        }

        return new PaymentResponse(
                request.transactionId(),
                "SUCCESS",
                getGatewayName(),
                "Payment processed successfully via HDFC"
        );

    }

    @Override
    public String getGatewayName() {

        return "HDFC";

    }

}