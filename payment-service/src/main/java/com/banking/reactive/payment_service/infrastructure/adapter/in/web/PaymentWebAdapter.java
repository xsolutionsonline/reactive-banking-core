package com.banking.reactive.payment_service.infrastructure.adapter.in.web;

import com.banking.payment.api.PaymentsApi;
import com.banking.payment.model.PaymentRequest;
import com.banking.payment.model.PaymentResponse;
import com.banking.reactive.payment_service.domain.model.Payment;
import com.banking.reactive.payment_service.domain.model.PaymentStatus;
import com.banking.reactive.payment_service.domain.service.PaymentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.time.OffsetDateTime;
import java.util.UUID;

/**
 * Adaptador de entrada que implementa el contrato definido en OpenAPI.
 * Sigue los principios de Arquitectura Hexagonal aislando el Dominio.
 */
@RestController
@RequiredArgsConstructor
@Slf4j
public class PaymentWebAdapter implements PaymentsApi {

    private final PaymentService paymentService;


    @Override
    public Mono<ResponseEntity<PaymentResponse>> _createPayment(Mono<PaymentRequest> paymentRequest, ServerWebExchange exchange) {
        return paymentRequest.flatMap(req -> {
            Payment domainPayment = new Payment(
                    req.getTransactionId().toString(),
                    req.getAccountOrigin(),
                    req.getAmount(),
                    req.getCurrency()
            );

            return paymentService.process(domainPayment)
                    .flatMap(status -> {
                        if (status == PaymentStatus.ACCEPTED) {
                            // SI ES ACEPTADO, LO GUARDAMOS EN REDIS
                            return paymentService.savePayment(domainPayment)
                                    .thenReturn(status);
                        }
                        return Mono.just(status);
                    })
                    .map(status -> {
                        PaymentResponse response = new PaymentResponse();
                        response.setTransactionId(req.getTransactionId());
                        // Mapeo SEGURO de estados
                        response.setStatus(status == PaymentStatus.ACCEPTED ?
                                PaymentResponse.StatusEnum.PENDING : PaymentResponse.StatusEnum.FAILED);
                        return ResponseEntity.accepted().body(response);
                    });
        });
    }

    @Override
    public Mono<ResponseEntity<PaymentResponse>> _getPaymentStatus(UUID transactionId, ServerWebExchange exchange) {
        {

            return paymentService.getPaymentDetails(transactionId.toString())
                    .map(payment -> {
                        PaymentResponse response = new PaymentResponse();
                        response.setTransactionId(UUID.fromString(payment.transactionId()));
                        response.setStatus(PaymentResponse.StatusEnum.COMPLETED); // Estado simulado
                        response.setCreatedAt(OffsetDateTime.now());
                        return ResponseEntity.ok(response);
                    })
                    // Si el servicio lanza error, devolvemos 404
                    .onErrorResume(e -> Mono.just(ResponseEntity.notFound().build()));
        }

    }
}