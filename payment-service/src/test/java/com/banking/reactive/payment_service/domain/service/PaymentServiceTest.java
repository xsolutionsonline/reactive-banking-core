package com.banking.reactive.payment_service.domain.service;

import com.banking.reactive.payment_service.domain.model.Payment;
import com.banking.reactive.payment_service.domain.model.PaymentStatus;
import com.banking.reactive.payment_service.domain.port.out.PaymentRepositoryPort;
import org.junit.jupiter.api.Test;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.math.BigDecimal;
import java.util.UUID;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class PaymentServiceTest {

    // Usaremos Mockito para el puerto de salida (Persistencia/Redis)
    private final PaymentRepositoryPort repositoryPort = mock(PaymentRepositoryPort.class);
    private final PaymentService paymentService = new PaymentService(repositoryPort);

    @Test
    void shouldRejectPaymentWhenBalanceIsInsufficient() {
        // GIVEN: Un pago de 100 USD y una cuenta con solo 50 USD
        Payment payment = new Payment(UUID.randomUUID(), "ACC-123", new BigDecimal("100.00"), "USD");
        when(repositoryPort.getBalance("ACC-123")).thenReturn(Mono.just(new BigDecimal("50.00")));

        // WHEN: Intentamos procesar
        Mono<PaymentStatus> result = paymentService.process(payment);

        // THEN: Esperamos un error de negocio o estado REJECTED
        StepVerifier.create(result)
                .expectNext(PaymentStatus.REJECTED_INSUFFICIENT_FUNDS)
                .verifyComplete();
    }
}
