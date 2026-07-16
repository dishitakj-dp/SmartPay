package com.dishita.smartpay.model;

public record PaymentResponse(

        String transactionId,
        String status,
        String gateway,
        String message

) {
}