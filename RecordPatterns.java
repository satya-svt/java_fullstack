/*
 * Concept: Record Patterns - Java 21
 *
 * Subtopics covered:
 * 1. Without Record Patterns
 * 2. With Record Patterns (instanceof deconstruction)
 * 3. Record Patterns with Switch
 *
 * Note: Record Patterns allow record components to be extracted directly.
 * Requires JDK 21 or later.
 */

public class RecordPatterns {

    record Student(String name, int marks) {}

    record Employee(String name, double salary) {}

    public static void main(String[] args) {
        System.out.println("=== 1. Without Record Patterns ===");
        withoutRecordPatterns();

        System.out.println("\n=== 2. With Record Patterns ===");
        withRecordPatterns();

        System.out.println("\n=== 3. Record Patterns with Switch ===");
        recordPatternsWithSwitch();
    }

    static void withoutRecordPatterns() {
        Object obj = new Student("Raghu", 90);

        if (obj instanceof Student) {

            Student student = (Student) obj;

            System.out.println(student.name());
            System.out.println(student.marks());
        }
    }

    static void withRecordPatterns() {
        Object obj = new Student("Raghu", 90);

        if (obj instanceof Student(String name, int marks)) {

            System.out.println("Name: " + name);
            System.out.println("Marks: " + marks);
        }
    }

    static void recordPatternsWithSwitch() {
        Object obj = new Student("Raghu", 90);

        String result = switch (obj) {

            case Student(String name, int marks) ->
                "Student: " + name + ", Marks: " + marks;

            case Employee(String name, double salary) ->
                "Employee: " + name + ", Salary: " + salary;

            default -> "Unknown Object";
        };

        System.out.println(result);
    }
}
