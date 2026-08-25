import java.util.function.Function;
import java.math.BigDecimal;

public class TransactionProcessor {
    public static void main(String[] args) {

        // 1. Primera función: Convertir String a BigDecimal (Parsing)
        Function<String, BigDecimal> parseAmount = BigDecimal::new;

        // 2. Segunda función: Aplicar comisión bancaria del 2%
        Function<BigDecimal, BigDecimal> applyCommission = amount ->
                amount.multiply(new BigDecimal("1.02"));

        // 3. Tercera función: Formatear a String con moneda
        Function<BigDecimal, String> formatCurrency = amount ->
                "USD " + amount.setScale(2, BigDecimal.ROUND_HALF_UP).toString();

        // COMPOSICIÓN SENIOR:
        // Creamos un pipeline que parsea, luego aplica comisión, y luego formatea.
        Function<String, String> fullPipeline = parseAmount
                .andThen(applyCommission)
                .andThen(formatCurrency);

        // Ejecución
        String result = fullPipeline.apply("1000.00");
        System.out.println(result); // Resultado: USD 1020.00
    }
}
