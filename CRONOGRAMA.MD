📅 Cronograma de Proyecto: "Reactive Banking Core"
He estructurado este roadmap para que apliquemos cada concepto de forma incremental, desde la infraestructura con Docker hasta el streaming con Kafka.

🛠️ Fase 0: Setup de Infraestructura (Local con Docker)
Día 1: El Entorno Maestro.

Instalación de Java 21 (usando SDKMAN).

Configuración de Docker Desktop.

Creación y ejecución del docker-compose.yml para levantar: PostgreSQL, MongoDB, Redis y el ecosistema Kafka.

📐 Fase 1: Diseño y Contratos (API First & DDD)
Día 2: Definición de Fronteras.

Identificación del Lenguaje Ubicuo para Tesorería.

Creación del contrato OpenAPI 3.0 (YAML) para los 3 endpoints principales.

Generación automática de código (interfaces y DTOs) para asegurar que el código sea fiel al contrato.

🧪 Fase 2: Desarrollo Core con TDD y Programación Funcional
Día 3: El Microservicio de Pagos (PostgreSQL).

Configuración de R2DBC (persistencia reactiva).

Implementación de lógica con TDD (JUnit 5 + StepVerifier).

Uso de Java Records e inmutabilidad para los modelos de dominio.

🎡 Fase 3: Comunicación Asíncrona (EDA & Kafka)
Día 4: Streaming de Eventos.

Integración de Spring Cloud Stream Kafka Binder.

Implementación del Transactional Outbox Pattern para que el pago y el evento sean atómicos.

Configuración de consumidores en accounting-service y audit-service.

🏎️ Fase 4: Alta Disponibilidad y Resiliencia (Redis & Patterns)
Día 5: Performance y Seguridad.

Implementación de Distributed Locks (Redlock) con Redis para evitar doble descuento de saldo.

Configuración de Circuit Breakers con Resilience4j para proteger las llamadas entre servicios.

Manejo de errores declarativo en WebFlux (onErrorResume, retry).