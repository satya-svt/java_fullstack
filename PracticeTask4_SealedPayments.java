/*
 * Practice Task 4 - Sealed Payment System
 *
 * Requirements:
 * 1. Create a sealed Payment class.
 * 2. Permitted subclasses: UpiPayment, CardPayment, CashPayment.
 * 3. Demonstrate inheritance restrictions.
 */

public class PracticeTask4_SealedPayments {

    static sealed abstract class Payment permits UpiPayment, CardPayment, CashPayment {
        abstract String process(double amount);
    }

    // final: cannot be extended further
    static final class UpiPayment extends Payment {
        @Override
        String process(double amount) {
            return "Paid %.2f via UPI".formatted(amount);
        }
    }

    // non-sealed: explicitly allows further extension
    static non-sealed class CardPayment extends Payment {
        @Override
        String process(double amount) {
            return "Paid %.2f via Card".formatted(amount);
        }
    }

    // Allowed because CardPayment is non-sealed
    static class CreditCardPayment extends CardPayment {
        @Override
        String process(double amount) {
            return "Paid %.2f via Credit Card".formatted(amount);
        }
    }

    // final: cannot be extended further
    static final class CashPayment extends Payment {
        @Override
        String process(double amount) {
            return "Paid %.2f via Cash".formatted(amount);
        }
    }

    // Compile-time error if uncommented because CryptoPayment is not permitted by Payment:
    // static final class CryptoPayment extends Payment {}

    public static void main(String[] args) {
        Payment[] payments = {
            new UpiPayment(),
            new CardPayment(),
            new CreditCardPayment(),
            new CashPayment()
        };

        for (Payment payment : payments) {
            System.out.println(payment.getClass().getSimpleName() + " -> " + payment.process(1500.0));
        }
    }
}
