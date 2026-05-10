# 📐 Fase 1: Diseño del Contrato (API First)

Para que nuestros 3 microservicios se hablen correctamente a futuro mediante EDA y Azure, definiremos el primer contrato para el `payment-service`.

## El Lenguaje Ubicuo de hoy: "Instrucción de Pago"

En lugar de términos genéricos, usaremos conceptos de tesorería real:

*   **TransactionId**: El identificador único de la operación.
*   **AccountingEntry**: El registro que escuchará el servicio contable.
*   **BalanceLock**: El bloqueo que haremos en Redis para evitar el "doble gasto".

---

## 📑 El Contrato OpenAPI 3.0 (payment-api.yaml)

Crea una carpeta llamada `api-spec` y dentro el archivo `payment-api.yaml`. Este contrato define los 3 endpoints que pediste para integrar luego con Kafka:
