package com.banking.reactive.payment_service.domain.service;

import com.banking.reactive.payment_service.domain.model.Payment;
import com.banking.reactive.payment_service.domain.model.PaymentStatus;
import com.banking.reactive.payment_service.domain.port.out.PaymentRepositoryPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;

public class PaymentService {
    private static final Logger log = LoggerFactory.getLogger(PaymentService.class);

    private final PaymentRepositoryPort repositoryPort;

    public PaymentService(PaymentRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    public Mono<PaymentStatus> process(Payment payment) {
        return repositoryPort.getBalance(payment.accountOrigin())
                .map(balance -> {
                    if (balance.compareTo(payment.amount()) < 0) {
                        return PaymentStatus.REJECTED_INSUFFICIENT_FUNDS;
                    }
                    return PaymentStatus.ACCEPTED;
                });
    }

    public Mono<Payment> getPaymentDetails(String transactionId) {
        return repositoryPort.findByTransactionId(transactionId)
                .switchIfEmpty(Mono.error(new RuntimeException("Transacción no encontrada")));
    }

    public Mono<Payment> savePayment(Payment payment) {
        return repositoryPort.save(payment)
                .doOnSuccess(p -> log.info("Pago persistido exitosamente: {}", p.transactionId()));
    }
}
