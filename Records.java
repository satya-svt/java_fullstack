/*
 * Concept: Records - Java 16
 *
 * Subtopics covered:
 * 1. Without Records (traditional boilerplate class)
 * 2. With Records
 * 3. Record with Compact Constructor Validation
 *
 * Note: Records reduce boilerplate when creating immutable data carrier classes.
 */

public class Records {

    // 2. With Records
    record StudentRecord(int id, String name, double marks) {}

    // 3. Record with Constructor Validation
    record Employee(int id, String name, double salary) {

        Employee {
            if (salary < 0) {
                throw new IllegalArgumentException("Invalid Salary");
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. Without Records ===");
        withoutRecords();

        System.out.println("\n=== 2. With Records ===");
        withRecords();

        System.out.println("\n=== 3. Record with Constructor Validation ===");
        recordWithValidation();
    }

    static void withoutRecords() {
        class Student {

            private final int id;
            private final String name;
            private final double marks;

            public Student(int id, String name, double marks) {
                this.id = id;
                this.name = name;
                this.marks = marks;
            }

            public int getId() {
                return id;
            }

            public String getName() {
                return name;
            }

            public double getMarks() {
                return marks;
            }
        }

        Student student = new Student(101, "Raghu", 90.5);

        System.out.println(student.getId());
        System.out.println(student.getName());
        System.out.println(student.getMarks());
    }

    static void withRecords() {
        StudentRecord student = new StudentRecord(101, "Raghu", 90.5);

        System.out.println(student.id());
        System.out.println(student.name());
        System.out.println(student.marks());

        System.out.println(student);
    }

    static void recordWithValidation() {
        Employee emp = new Employee(101, "Raghu", 50000);

        System.out.println(emp);
    }
}
