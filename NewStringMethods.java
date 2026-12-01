/*
 * Concept: New String Methods - Java 11 & Java 15
 *
 * Subtopics covered:
 * 1. isBlank() - Java 11
 * 2. strip(), stripLeading(), stripTrailing() - Java 11
 * 3. repeat() - Java 11
 * 4. lines() - Java 11
 * 5. String.formatted() - Java 15
 */

public class NewStringMethods {

    public static void main(String[] args) {
        System.out.println("=== 1. isBlank() ===");
        testIsBlank();

        System.out.println("\n=== 2. strip(), stripLeading(), stripTrailing() ===");
        testStrip();

        System.out.println("\n=== 3. repeat() ===");
        testRepeat();

        System.out.println("\n=== 4. lines() ===");
        testLines();

        System.out.println("\n=== 5. String.formatted() - Java 15 ===");
        testFormatted();
    }

    static void testIsBlank() {
        String name = "   ";

        System.out.println(name.isEmpty());
        System.out.println(name.isBlank());
    }

    static void testStrip() {
        String name = "   Raghu   ";

        System.out.println(name.strip());

        System.out.println(name.stripLeading());

        System.out.println(name.stripTrailing());
    }

    static void testRepeat() {
        String message = "Java ";

        System.out.println(message.repeat(3));
    }

    static void testLines() {
        String data = """
                Java
                Python
                JavaScript
                """;

        data.lines().forEach(System.out::println);
    }

    static void testFormatted() {
        String name = "Raghu";
        int age = 26;

        String result = "Name: %s, Age: %d".formatted(name, age);

        System.out.println(result);
    }
}
