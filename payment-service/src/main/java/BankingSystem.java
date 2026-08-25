import java.math.BigDecimal;

public class BankingSystem {
    public static void main(String[] args) {
        // Implementación rápida mediante Lambda
        TransactionValidator amountLimitValidator = (amount, currency) ->
                amount.compareTo(new BigDecimal("5000")) <= 0;

        // Implementación de lógica compleja (ej. solo USD permitido)
        TransactionValidator currencyValidator = (amount, currency) ->
                "USD".equalsIgnoreCase(currency);

        // Uso en el flujo
        BigDecimal txAmount = new BigDecimal("4500");
        String txCurrency = "USD";

        if (amountLimitValidator.isValid(txAmount, txCurrency)) {
            System.out.println("Transacción permitida por límite de monto");
        }
    }
}