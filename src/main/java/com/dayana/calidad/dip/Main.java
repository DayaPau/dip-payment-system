package com.dayana.calidad.dip;

public class Main {

    public static void main(String[] args) {
        PaymentProcessor creditCardProcessor =
                new PaymentProcessor(new CreditCardPayment());

        PaymentProcessor paypalProcessor =
                new PaymentProcessor(new PayPalPayment());

        PaymentProcessor cryptoProcessor =
                new PaymentProcessor(new CryptoPayment());

        creditCardProcessor.makePayment(150.0);
        System.out.println("------------------------------");

        paypalProcessor.makePayment(200.0);
        System.out.println("------------------------------");

        cryptoProcessor.makePayment(500.0);
    }
}
