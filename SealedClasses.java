/*
 * Concept: Sealed Classes - Java 17
 *
 * Subtopics covered:
 * 1. Without Sealed Classes
 * 2. With Sealed Classes
 * 3. Sealed Class with non-sealed Class
 *
 * Note: Sealed Classes restrict which classes can extend or implement a type.
 */

public class SealedClasses {

    // 1. Without Sealed Classes
    static class WithoutSealed {
        static class Vehicle {}
        static class Car extends Vehicle {}
        static class Bike extends Vehicle {}
        static class Truck extends Vehicle {}
    }

    // 2. With Sealed Classes
    static class WithSealed {
        static sealed class Vehicle permits Car, Bike {}
        static final class Car extends Vehicle {}
        static final class Bike extends Vehicle {}
    }

    // 3. Sealed Class with non-sealed Class
    static sealed class Payment permits UpiPayment, CardPayment {}
    static final class UpiPayment extends Payment {}
    static non-sealed class CardPayment extends Payment {}
    static class CreditCard extends CardPayment {}

    public static void main(String[] args) {
        System.out.println("=== 1. Without Sealed Classes ===");
        withoutSealedClasses();

        System.out.println("\n=== 2. With Sealed Classes ===");
        withSealedClasses();

        System.out.println("\n=== 3. Sealed Class with non-sealed Class ===");
        sealedWithNonSealed();
    }

    static void withoutSealedClasses() {
        WithoutSealed.Vehicle vehicle = new WithoutSealed.Car();

        System.out.println(vehicle.getClass().getSimpleName());
    }

    static void withSealedClasses() {
        WithSealed.Vehicle vehicle = new WithSealed.Car();

        System.out.println(vehicle.getClass().getSimpleName());
    }

    static void sealedWithNonSealed() {
        Payment payment = new UpiPayment();

        System.out.println(payment.getClass().getSimpleName());
    }
}
