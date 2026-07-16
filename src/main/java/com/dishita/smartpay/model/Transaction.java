package com.dishita.smartpay.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record Transaction(

        String transactionId,
        String customerId,
        String merchantId,
        BigDecimal amount,
        String currency,
        String gateway,
        String status,
        LocalDateTime timestamp

) {
}