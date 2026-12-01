/*
 * Practice Task 5 - Modern String Processing
 *
 * Requirements:
 * 1. Remove unwanted spaces (strip, stripLeading, stripTrailing).
 * 2. Check blank strings (isBlank).
 * 3. Repeat a given message (repeat).
 * 4. Split multiline text using lines().
 * 5. Format student details using formatted().
 */

public class PracticeTask5_ModernStrings {

    public static void main(String[] args) {
        // 1. Remove unwanted spaces
        String rawName = "   Raghu   ";
        System.out.println("strip(): '" + rawName.strip() + "'");
        System.out.println("stripLeading(): '" + rawName.stripLeading() + "'");
        System.out.println("stripTrailing(): '" + rawName.stripTrailing() + "'");

        // 2. Check blank strings
        String blankInput = "   \t  ";
        System.out.println("isEmpty(): " + blankInput.isEmpty());
        System.out.println("isBlank(): " + blankInput.isBlank());

        // 3. Repeat a given message
        String banner = "Java ".repeat(3);
        System.out.println("repeat(3): " + banner);

        // 4. Split multiline text using lines()
        String courses = """
                Java
                Python
                JavaScript
                """;
        System.out.println("Courses via lines():");
        courses.lines().forEach(line -> System.out.println("- " + line));

        // 5. Format student details using formatted()
        String studentName = rawName.strip();
        int age = 26;
        double marks = 90.5;
        String summary = "Student: %s, Age: %d, Marks: %.1f".formatted(studentName, age, marks);
        System.out.println(summary);
    }
}
