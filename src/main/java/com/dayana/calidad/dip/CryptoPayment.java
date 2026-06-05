package com.dayana.calidad.dip;

/**
 * Implementacion concreta para pagos mediante criptomoneda.
 */
public class CryptoPayment implements PaymentMethod {

    @Override
    public void processPayment(double amount) {
        System.out.printf("Procesando pago con criptomoneda: $%.2f%n", amount);
    }
}
