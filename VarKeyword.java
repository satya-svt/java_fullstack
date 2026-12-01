/*
 * Concept: var Keyword (Local Variable Type Inference) - Java 10
 *
 * Subtopics covered:
 * 1. Without var (explicit types)
 * 2. With var (type inference)
 * 3. var with Collections
 *
 * Note: var provides local variable type inference at compile time.
 * It does not make Java dynamically typed.
 */

import java.util.*;

public class VarKeyword {

    public static void main(String[] args) {
        System.out.println("=== 1. Without var ===");
        withoutVar();

        System.out.println("\n=== 2. With var ===");
        withVar();

        System.out.println("\n=== 3. var with Collections ===");
        varWithCollections();
    }

    static void withoutVar() {
        String name = "Raghu";
        int age = 26;
        double marks = 89.5;
        boolean isPassed = true;

        System.out.println(name);
        System.out.println(age);
        System.out.println(marks);
        System.out.println(isPassed);
    }

    static void withVar() {
        var name = "Raghu";
        var age = 26;
        var marks = 89.5;
        var isPassed = true;

        System.out.println(name);
        System.out.println(age);
        System.out.println(marks);
        System.out.println(isPassed);
    }

    static void varWithCollections() {
        var names = new ArrayList<String>();

        names.add("Raghu");
        names.add("Kiran");
        names.add("Arun");

        for (var name : names) {
            System.out.println(name);
        }
    }
}
