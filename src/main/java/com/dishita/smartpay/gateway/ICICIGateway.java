package com.dishita.smartpay.gateway;

import com.dishita.smartpay.model.PaymentRequest;
import com.dishita.smartpay.model.PaymentResponse;
import org.springframework.stereotype.Component;

@Component
public class ICICIGateway implements PaymentGateway {

    @Override
    public PaymentResponse processPayment(PaymentRequest request) {

        return new PaymentResponse(
                request.transactionId(),
                "SUCCESS",
                getGatewayName(),
                "Payment processed successfully via ICICI"
        );

    }

    @Override
    public String getGatewayName() {

        return "ICICI";

    }

}