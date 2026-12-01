/*
 * Practice Task 3 - Pattern Matching
 *
 * Requirements:
 * 1. Accept different object types (String, Integer, Double, etc.).
 * 2. Check String, Integer, and Double values.
 * 3. Use instanceof pattern matching.
 * 4. Use pattern matching with switch (Java 21).
 */

import java.util.List;

public class PracticeTask3_PatternMatching {

    public static void main(String[] args) {
        List<Object> items = List.of("Hello Java", 42, 98.5, true);

        System.out.println("=== Using instanceof Pattern Matching ===");
        for (Object obj : items) {
            inspectWithInstanceof(obj);
        }

        System.out.println("\n=== Using Switch Pattern Matching ===");
        for (Object obj : items) {
            System.out.println(inspectWithSwitch(obj));
        }
    }

    static void inspectWithInstanceof(Object obj) {
        if (obj instanceof String s) {
            System.out.println("String value: \"" + s + "\" (length=" + s.length() + ")");
        } else if (obj instanceof Integer i) {
            System.out.println("Integer value: " + i + " (doubled=" + (i * 2) + ")");
        } else if (obj instanceof Double d) {
            System.out.println("Double value: " + d + " (rounded=" + Math.round(d) + ")");
        } else {
            System.out.println("Unknown type: " + obj);
        }
    }

    static String inspectWithSwitch(Object obj) {
        return switch (obj) {
            case String s -> "String: " + s;
            case Integer i -> "Integer: " + i;
            case Double d -> "Double: " + d;
            default -> "Unknown Type: " + obj;
        };
    }
}
