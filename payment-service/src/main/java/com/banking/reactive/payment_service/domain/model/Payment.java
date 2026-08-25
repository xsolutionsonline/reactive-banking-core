package com.banking.reactive.payment_service.domain.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.UUID;

public record Payment(
        @JsonProperty("transactionId") String transactionId,
        @JsonProperty("accountOrigin") String accountOrigin,
        @JsonProperty("amount") BigDecimal amount,
        @JsonProperty("currency") String currency
) {}
