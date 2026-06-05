# Sistema de Pagos — Dependency Inversion Principle

Proyecto Maven desarrollado para demostrar la aplicacion del principio de inversion de dependencias, conocido como **Dependency Inversion Principle (DIP)**.

## Problema solucionado

En el codigo inicial, `PaymentProcessor` dependia directamente de `CreditCardPayment`. Esto impedia utilizar otros metodos de pago sin modificar la clase principal.

La solucion introduce la interfaz `PaymentMethod`, haciendo que `PaymentProcessor` dependa de una abstraccion y reciba la implementacion mediante inyeccion por constructor.

## Clases principales

- `PaymentMethod`: abstraccion comun para cualquier metodo de pago.
- `CreditCardPayment`: pago con tarjeta de credito.
- `PayPalPayment`: pago mediante PayPal.
- `CryptoPayment`: pago mediante criptomoneda.
- `PaymentProcessor`: modulo de alto nivel que procesa el pago.
- `Main`: crea e inyecta las implementaciones concretas.

## Ejecutar el proyecto

```powershell
mvn clean compile
java -cp target/classes com.dayana.calidad.dip.Main
```

## Ejecutar las pruebas

```powershell
mvn clean test
```

## Salida esperada

```text
Iniciando proceso de pago...
Procesando pago con tarjeta de credito: $150.00
Pago completado.
------------------------------
Iniciando proceso de pago...
Procesando pago con PayPal: $200.00
Pago completado.
------------------------------
Iniciando proceso de pago...
Procesando pago con criptomoneda: $500.00
Pago completado.
```

## Reflexion

El principio DIP permite que los modulos de alto nivel dependan de abstracciones en lugar de implementaciones concretas. En este proyecto, `PaymentProcessor` ya no crea internamente un metodo de pago. La dependencia se entrega desde `Main`, reduciendo el acoplamiento y facilitando la extension y las pruebas del sistema.
