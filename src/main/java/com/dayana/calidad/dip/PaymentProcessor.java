package com.dayana.calidad.dip;

import java.util.Objects;

/**
 * Modulo de alto nivel que depende de la abstraccion PaymentMethod.
 */
public class PaymentProcessor {

    private final PaymentMethod paymentMethod;

    /**
     * Inyeccion de dependencia mediante constructor.
     *
     * @param paymentMethod metodo de pago que se utilizara
     */
    public PaymentProcessor(PaymentMethod paymentMethod) {
        this.paymentMethod = Objects.requireNonNull(
                paymentMethod,
                "El metodo de pago no puede ser nulo"
        );
    }

    public void makePayment(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor que cero");
        }

        System.out.println("Iniciando proceso de pago...");
        paymentMethod.processPayment(amount);
        System.out.println("Pago completado.");
    }
}
