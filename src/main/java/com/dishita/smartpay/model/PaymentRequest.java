package com.dishita.smartpay.model;
import java.math.BigDecimal;
public record PaymentRequest(
        String transactionId,//Id is called camelCase
        String customerId,
        String merchantId,
        BigDecimal amount,
        String currency
) {
}
