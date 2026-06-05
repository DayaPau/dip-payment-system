package com.dayana.calidad.dip;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PaymentProcessorTest {

    @Test
    void debeDelegarElPagoAlMetodoInyectado() {
        RecordingPaymentMethod paymentMethod = new RecordingPaymentMethod();
        PaymentProcessor processor = new PaymentProcessor(paymentMethod);

        processor.makePayment(125.50);

        assertEquals(1, paymentMethod.numberOfCalls);
        assertEquals(125.50, paymentMethod.lastAmount, 0.001);
    }

    @Test
    void debeAceptarDiferentesMetodosDePago() {
        assertDoesNotThrow(() ->
                new PaymentProcessor(new CreditCardPayment()).makePayment(50.0)
        );

        assertDoesNotThrow(() ->
                new PaymentProcessor(new PayPalPayment()).makePayment(75.0)
        );

        assertDoesNotThrow(() ->
                new PaymentProcessor(new CryptoPayment()).makePayment(100.0)
        );
    }

    @Test
    void debeRechazarMontosNoPositivos() {
        PaymentProcessor processor = new PaymentProcessor(new RecordingPaymentMethod());

        assertThrows(IllegalArgumentException.class, () -> processor.makePayment(0));
        assertThrows(IllegalArgumentException.class, () -> processor.makePayment(-10));
    }

    @Test
    void debeRechazarMetodoDePagoNulo() {
        assertThrows(NullPointerException.class, () -> new PaymentProcessor(null));
    }

    private static class RecordingPaymentMethod implements PaymentMethod {
        private double lastAmount;
        private int numberOfCalls;

        @Override
        public void processPayment(double amount) {
            lastAmount = amount;
            numberOfCalls++;
        }
    }
}
