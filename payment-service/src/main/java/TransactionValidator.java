import java.math.BigDecimal;

@FunctionalInterface
public interface TransactionValidator {
    // El único método abstracto que define la "función"
    boolean isValid(BigDecimal amount, String currency);

    // Métodos por defecto permitidos
    default void logValidation() {
        System.out.println("Ejecutando validación de seguridad...");
    }
}
