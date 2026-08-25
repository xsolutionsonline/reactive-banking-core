import java.math.BigDecimal;
import java.util.function.Consumer;

public class PaymentProcessor {

    public void processPayment(String txId, BigDecimal amount, Consumer<String> onSuccess) {
        // 1. Lógica de negocio (simulada)
        System.out.println("Procesando pago " + txId + " por: " + amount);

        // 2. Ejecución del consumidor
        // El procesador NO SABE qué hará onSuccess, solo le entrega el resultado
        onSuccess.accept("TRANSACCION_EXITOSA: " + txId);
    }

    public static void main(String[] args) {
        PaymentProcessor processor = new PaymentProcessor();

        // Definición de Consumidores (Efectos secundarios)
        Consumer<String> logConsumer = msg -> System.out.println("[LOG]: " + msg);
        Consumer<String> auditConsumer = msg -> System.out.println("[AUDITORIA DB]: Guardando estado...");

        // Composición de consumidores usando andThen
        Consumer<String> combinedAction = logConsumer.andThen(auditConsumer);

        // Uso práctico
        processor.processPayment("TX-9988", new BigDecimal("150.00"), combinedAction);
    }
}
