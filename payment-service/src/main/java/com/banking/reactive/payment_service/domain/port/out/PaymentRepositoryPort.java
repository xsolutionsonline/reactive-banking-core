package com.banking.reactive.payment_service.domain.port.out;

import reactor.core.publisher.Mono;
import java.math.BigDecimal;

public interface PaymentRepositoryPort {
    Mono<BigDecimal> getBalance(String accountId);
}