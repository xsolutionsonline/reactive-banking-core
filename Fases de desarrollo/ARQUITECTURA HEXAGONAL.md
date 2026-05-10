# 🏛️ 1. Arquitectura Hexagonal (Puertos y Adaptadores)

En banca, la lógica de "cómo se procesa un pago" (el Dominio) no debe cambiar si decidimos migrar de PostgreSQL a Oracle o de Kafka a Azure Service Bus. Por eso, usaremos Arquitectura Hexagonal.

## Estructura de Carpetas (Packaging Senior)

Bajo `src/main/java/com/banking/payment/`, crea esta estructura jerárquica para aislar el corazón del sistema:

*   **`domain/` (El Interior del Hexágono)**: Contiene el lenguaje ubicuo y reglas de negocio. No depende de ningún framework (ni siquiera de Spring).
    *   **`model/`**: Java Records (Inmutabilidad) para `Payment`, `Balance`, etc.
    *   **`service/`**: Lógica de negocio pura.
    *   **`port/in/`**: Interfaces que definen qué puede hacer el mundo exterior con nuestro dominio (Casos de Uso).
    *   **`port/out/`**: Interfaces que definen qué necesita el dominio del exterior (Persistencia, Mensajería).
*   **`application/`**: Orquestación y configuración de Spring.
    *   **`config/`**: Beans de configuración (Redis, Kafka, R2DBC).
*   **`infrastructure/` (El Exterior del Hexágono)**: Implementaciones técnicas (Adaptadores).
    *   **`adapter/in/web/`**: Controllers que implementan las interfaces generadas por OpenAPI.
    *   **`adapter/out/persistence/`**: Repositorios reactivos para PostgreSQL y Redis.
    *   **`adapter/out/messaging/`**: Productores de eventos de Kafka.

---

## 📐 2. API First: El Contrato payment-api.yaml

Este contrato es nuestra "promesa" al negocio y a los demás microservicios (accounting y audit).

Crea el archivo en `reactive-banking-core/api-spec/payment-api.yaml`. Aquí definiremos los 3 endpoints clave para nuestro flujo EDA.

---

## ⚙️ 3. Generación Automática de Código

Para asegurar que el código sea fiel al contrato, configuraremos el plugin en el `pom.xml` de `payment-service`.

Agrega esto en la sección `<plugins>` de tu `pom.xml`:
