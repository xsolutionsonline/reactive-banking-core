package com.banking.reactive.payment_service.infrastructure.config;

import com.banking.reactive.payment_service.domain.port.out.PaymentRepositoryPort;
import com.banking.reactive.payment_service.domain.service.PaymentService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.mockito.Mockito;

@Configuration
public class DomainConfig {

    @Bean
    public PaymentService paymentService(PaymentRepositoryPort paymentRepositoryPort) {
        return new PaymentService(paymentRepositoryPort);
    }

    @Bean
    public PaymentRepositoryPort paymentRepositoryPort() {
        // Tip Senior: Creamos un Mock temporal para que el contexto levante
        // mientras implementamos Redis/PostgreSQL
        return Mockito.mock(PaymentRepositoryPort.class);
    }
}
