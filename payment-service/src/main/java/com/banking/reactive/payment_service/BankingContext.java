package com.banking.reactive.payment_service;

import java.math.BigDecimal;
import java.util.function.BinaryOperator;
import java.util.function.Predicate;

public class BankingContext {

    public static void main(String[] args) {
        // 1. Definición de la estrategia (Lambda)
        // Recibe monto y porcentaje, devuelve el cálculo de la comisión
        BinaryOperator<BigDecimal> standardCommission = (amount, rate) -> amount.multiply(rate);

        // 2. Definición de una regla de validación (Lambda)
        Predicate<BigDecimal> isHighValue = amount -> amount.compareTo(new BigDecimal("10000")) > 0;

        BigDecimal transactionAmount = new BigDecimal("15000");
        BigDecimal rate = new BigDecimal("0.05");

        // 3. Uso práctico
        if (isHighValue.test(transactionAmount)) {
            BigDecimal result = standardCommission.apply(transactionAmount, rate);
            System.out.println("Comisión aplicada: " + result);
        }
    }
}
