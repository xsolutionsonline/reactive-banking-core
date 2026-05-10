package com.banking.reactive.payment_service.domain.service;


import com.banking.reactive.payment_service.domain.model.Payment;
import com.banking.reactive.payment_service.domain.model.PaymentStatus;
import com.banking.reactive.payment_service.domain.port.out.PaymentRepositoryPort;
import reactor.core.publisher.Mono;

public class PaymentService {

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
}
