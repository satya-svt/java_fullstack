/*
 * Practice Task 1 - Student Management using Records
 *
 * Requirements:
 * 1. Create a Student record with Student ID, Student Name, and Marks.
 * 2. Create at least three students.
 * 3. Store students in a List.
 * 4. Display all students.
 * 5. Use a switch expression to display grades.
 */

import java.util.List;

public class PracticeTask1_StudentManagement {

    record Student(int id, String name, int marks) {}

    public static void main(String[] args) {
        List<Student> students = List.of(
            new Student(101, "Raghu", 95),
            new Student(102, "Kiran", 82),
            new Student(103, "Arun", 68),
            new Student(104, "Sneha", 45)
        );

        System.out.println("Student Report:");
        for (Student student : students) {
            String grade = switch (student.marks() / 10) {
                case 10, 9 -> "A Grade";
                case 8 -> "B Grade";
                case 7 -> "C Grade";
                case 6 -> "D Grade";
                default -> "Fail";
            };

            System.out.println("ID: %d, Name: %s, Marks: %d, Grade: %s"
                .formatted(student.id(), student.name(), student.marks(), grade));
        }
    }
}
