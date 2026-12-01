/*
 * Concept: Pattern Matching with instanceof - Java 16
 *
 * Subtopics covered:
 * 1. Without Pattern Matching
 * 2. With Pattern Matching
 * 3. Pattern Matching with Conditions
 *
 * Note: Pattern Matching simplifies type checking and casting.
 */

public class PatternMatchingInstanceof {

    public static void main(String[] args) {
        System.out.println("=== 1. Without Pattern Matching ===");
        withoutPatternMatching();

        System.out.println("\n=== 2. With Pattern Matching ===");
        withPatternMatching();

        System.out.println("\n=== 3. Pattern Matching with Conditions ===");
        patternMatchingWithConditions();
    }

    static void withoutPatternMatching() {
        Object obj = "Hello Java";

        if (obj instanceof String) {

            String value = (String) obj;

            System.out.println(value.length());
        }
    }

    static void withPatternMatching() {
        Object obj = "Hello Java";

        if (obj instanceof String value) {

            System.out.println(value.length());
        }
    }

    static void patternMatchingWithConditions() {
        Object obj = "Raghu";

        if (obj instanceof String name && name.length() > 3) {

            System.out.println("Valid Name: " + name);
        }
    }
}
