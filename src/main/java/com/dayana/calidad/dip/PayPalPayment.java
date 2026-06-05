package com.dayana.calidad.dip;

/**
 * Implementacion concreta para pagos mediante PayPal.
 */
public class PayPalPayment implements PaymentMethod {

    @Override
    public void processPayment(double amount) {
        System.out.printf("Procesando pago con PayPal: $%.2f%n", amount);
    }
}
