package com.dayana.calidad.dip;

/**
 * Abstraccion que representa cualquier metodo de pago.
 */
public interface PaymentMethod {

    void processPayment(double amount);
}
