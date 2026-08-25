package com.banking.reactive.payment_service.infrastructure.config;

import com.banking.reactive.payment_service.domain.port.out.PaymentRepositoryPort;
import com.banking.reactive.payment_service.domain.service.PaymentService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DomainConfig {

    /**
     * El Servicio de Dominio se mantiene puro.
     * Spring inyectará aquí la implementación de Redis automáticamente
     * gracias a que marcamos el RedisPaymentAdapter con @Component.
     */
    @Bean
    public PaymentService paymentService(PaymentRepositoryPort paymentRepositoryPort) {
        return new PaymentService(paymentRepositoryPort);
    }

    // ELIMINAMOS el Bean paymentRepositoryPort() que tenía el Mock.
    // Spring ahora usará la clase real RedisPaymentAdapter.
}