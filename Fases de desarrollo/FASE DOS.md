# 🧪 Fase 2: Creación del Proyecto Base en Spring Boot 3.3

Ahora vamos a generar la estructura del `payment-service` usando Java 21.

**Spring Initializr**: Dirígete a [https://start.spring.io/](https://start.spring.io/)

**Configuración**:
*   **Project**: Maven.
*   **Language**: Java (Version 21).
*   **Framework**: Spring Boot: 3.3.x.

## Dependencies:
*   Spring Reactive Web (WebFlux).
*   Spring Data R2DBC (PostgreSQL Reactivo).
*   Spring Data Reactive Redis.
*   Spring Cloud Stream (para Kafka más adelante).
*   Validation y Lombok.

---

## 📐 Paso 1.1: Definición Completa de payment-api.yaml

Crea el archivo en `api-spec/payment-api.yaml`. He incluido los esquemas para que Spring Boot pueda validar los campos automáticamente (como que el monto sea positivo).

---

## 🧪 Paso 1.2: Configuración de Generación de Código (Maven)

Para practicar API First de verdad, no escribiremos los DTOs (`PaymentRequest`, `PaymentResponse`) a mano. El plugin de OpenAPI lo hará por nosotros.

Agrega esto a tu `pom.xml` dentro de `<plugins>`: archivo `plugins.xml`
