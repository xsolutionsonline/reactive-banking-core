package com.banking.reactive.payment_service.bdd.steps;

import com.banking.reactive.payment_service.domain.port.out.PaymentRepositoryPort;
import io.cucumber.spring.CucumberContextConfiguration;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.reactive.AutoConfigureWebTestClient;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

@CucumberContextConfiguration
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureWebTestClient // Esto ya crea el bean WebTestClient internamente
public class CucumberSpringConfiguration {
    @MockitoBean
    private PaymentRepositoryPort paymentRepositoryPort;
}