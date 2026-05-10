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
        return paymentRequest
                .doOnNext(req -> log.info("Iniciando procesamiento de pago para transacción: {}", req.getTransactionId()))
                .flatMap(req -> {
                    // 1. Mapeo de DTO (OpenAPI) a Modelo de Dominio
                    // Mantenemos el dominio puro e independiente de la API externa
                    Payment domainPayment = new Payment(
                            req.getTransactionId(),
                            req.getAccountOrigin(),
                            req.getAmount(),
                            req.getCurrency()
                    );

                    // 2. Ejecución de la lógica de negocio en el Servicio de Dominio
                    return paymentService.process(domainPayment)
                            .map(status -> {
                                PaymentResponse response = new PaymentResponse();
                                response.setTransactionId(req.getTransactionId());

                                // Mapeo explícito para evitar el error de valueOf
                                if (status == PaymentStatus.ACCEPTED) {
                                    response.setStatus(PaymentResponse.StatusEnum.PENDING); // O PROCESSING
                                } else {
                                    response.setStatus(PaymentResponse.StatusEnum.FAILED);
                                }

                                response.setCreatedAt(OffsetDateTime.now());
                                return ResponseEntity.accepted().body(response);
                            });
                })
                .doOnError(e -> log.error("Error crítico procesando instrucción de pago", e));
    }

    @Override
    public Mono<ResponseEntity<PaymentResponse>> _getPaymentStatus(UUID transactionId, ServerWebExchange exchange) {
        {

            // TODO: Implementar consulta en base de datos reactiva (R2DBC/Redis)
            log.warn("Consulta de estado solicitada para {}, pero la persistencia aún no está conectada", transactionId);
            return Mono.just(ResponseEntity.notFound().build());
        }

    }
}