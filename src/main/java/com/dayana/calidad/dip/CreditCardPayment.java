package com.dayana.calidad.dip;

/**
 * Implementacion concreta para pagos con tarjeta de credito.
 */
public class CreditCardPayment implements PaymentMethod {

    @Override
    public void processPayment(double amount) {
        System.out.printf("Procesando pago con tarjeta de credito: $%.2f%n", amount);
    }
}
