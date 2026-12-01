/*
 * Concept: Pattern Matching with Switch - Java 21
 *
 * Subtopics covered:
 * 1. Without Pattern Matching (if-else instanceof chain)
 * 2. With Pattern Matching (switch type patterns)
 *
 * Note: Requires JDK 21 or later.
 */

public class PatternMatchingSwitch {

    public static void main(String[] args) {
        System.out.println("=== 1. Without Pattern Matching ===");
        withoutPatternMatching();

        System.out.println("\n=== 2. With Pattern Matching ===");
        withPatternMatching();
    }

    static void withoutPatternMatching() {
        Object obj = "Hello Java";

        if (obj instanceof String) {
            System.out.println("String: " + obj);
        } else if (obj instanceof Integer) {
            System.out.println("Integer: " + obj);
        } else if (obj instanceof Double) {
            System.out.println("Double: " + obj);
        } else {
            System.out.println("Unknown Type");
        }
    }

    static void withPatternMatching() {
        Object obj = "Hello Java";

        String result = switch (obj) {

            case String s -> "String: " + s;

            case Integer i -> "Integer: " + i;

            case Double d -> "Double: " + d;

            default -> "Unknown Type";
        };

        System.out.println(result);
    }
}
