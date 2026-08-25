package com.banking.reactive.payment_service.infrastructure.adapter.out.redis;

import com.banking.reactive.payment_service.domain.model.Payment;
import com.banking.reactive.payment_service.domain.port.out.PaymentRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.ReactiveRedisTemplate;
import org.springframework.data.redis.core.ReactiveStringRedisTemplate;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.time.Duration;

@Component
@RequiredArgsConstructor
public class RedisPaymentAdapter implements PaymentRepositoryPort {

    private final ReactiveRedisTemplate<String, Payment> reactivePaymentRedisTemplate;
    private final ReactiveStringRedisTemplate reactiveStringRedisTemplate;

    private static final String PAYMENT_KEY = "payment:";
    private static final String BALANCE_KEY = "balance:";

    @Override
    public Mono<Payment> findByTransactionId(String transactionId) {
        return reactivePaymentRedisTemplate.opsForValue().get(PAYMENT_KEY + transactionId);
    }

    @Override
    public Mono<BigDecimal> getBalance(String accountId) {
        return reactiveStringRedisTemplate.opsForValue().get(BALANCE_KEY + accountId)
                .map(BigDecimal::new) // Convierte el String de Redis a BigDecimal
                .switchIfEmpty(Mono.just(new BigDecimal("1000.00"))); // Saldo inicial por defecto
    }

    // Recuerda añadir el método save en tu puerto para poder guardar
    @Override
    public Mono<Payment> save(Payment payment) {
        return reactivePaymentRedisTemplate.opsForValue()
                .set(PAYMENT_KEY + payment.transactionId(), payment, Duration.ofHours(24))
                .thenReturn(payment); // Retornamos el objeto para seguir el flujo reactivo
    }
}