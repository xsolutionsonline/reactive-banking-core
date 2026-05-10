# 🧪 Fase 1: TDD - El Test Unitario del Corazón (Domain)

En la Arquitectura Hexagonal, el Dominio no sabe nada de Spring, ni de OpenAPI, ni de bases de datos. Por eso, nuestro primer test será una prueba de negocio pura sobre el servicio de dominio.

**Objetivo:** Validar que no se pueda procesar un pago si el saldo es insuficiente.

1.  Crea la carpeta: `src/test/java/com/banking/payment/domain/service/`
2.  Crea la clase `PaymentServiceTest`.

> **💡 Nota del Senior:** Este test va a fallar (ni siquiera va a compilar) porque aún no hemos creado las clases `Payment`, `PaymentService` ni el Port. Eso es TDD Puro: Rojo -> Verde -> Refactor.
