package com.banking.reactive.payment_service.domain.port.out;

import com.banking.reactive.payment_service.domain.model.Payment;
import reactor.core.publisher.Mono;
import java.math.BigDecimal;

public interface PaymentRepositoryPort {
    Mono<BigDecimal> getBalance(String accountId);
    Mono<Payment> findByTransactionId(String transactionId);
    Mono<Payment> save(Payment payment);
}