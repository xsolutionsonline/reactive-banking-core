package com.banking.reactive.payment_service.domain.model;

import java.math.BigDecimal;
import java.util.UUID;

public record Payment(
        UUID transactionId,
        String accountOrigin,
        BigDecimal amount,
        String currency
) {}
