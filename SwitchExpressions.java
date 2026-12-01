/*
 * Concept: Switch Expressions - Java 14
 *
 * Subtopics covered:
 * 1. Without Switch Expressions
 * 2. With Switch Expressions (arrow syntax)
 * 3. Student Grading - Without Switch Expressions
 * 4. Student Grading - With Switch Expressions
 * 5. Switch Expression - Using yield
 *
 * Note: Switch Expressions return values directly and do not fall through.
 */

public class SwitchExpressions {

    public static void main(String[] args) {
        System.out.println("=== 1. Without Switch Expressions ===");
        withoutSwitchExpressions();

        System.out.println("\n=== 2. With Switch Expressions ===");
        withSwitchExpressions();

        System.out.println("\n=== 3. Student Grading - Without Switch Expressions ===");
        gradingWithoutSwitchExpressions();

        System.out.println("\n=== 4. Student Grading - With Switch Expressions ===");
        gradingWithSwitchExpressions();

        System.out.println("\n=== 5. Switch Expression - Using yield ===");
        switchExpressionUsingYield();
    }

    static void withoutSwitchExpressions() {
        int day = 2;
        String result;

        switch (day) {

            case 1:
                result = "Monday";
                break;

            case 2:
                result = "Tuesday";
                break;

            case 3:
                result = "Wednesday";
                break;

            default:
                result = "Invalid Day";
        }

        System.out.println(result);
    }

    static void withSwitchExpressions() {
        int day = 2;

        String result = switch (day) {

            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            default -> "Invalid Day";
        };

        System.out.println(result);
    }

    static void gradingWithoutSwitchExpressions() {
        int marks = 85;
        String grade;

        switch (marks / 10) {

            case 10:
            case 9:
                grade = "A Grade";
                break;

            case 8:
                grade = "B Grade";
                break;

            case 7:
                grade = "C Grade";
                break;

            case 6:
                grade = "D Grade";
                break;

            default:
                grade = "Fail";
        }

        System.out.println(grade);
    }

    static void gradingWithSwitchExpressions() {
        int marks = 85;

        String grade = switch (marks / 10) {

            case 10, 9 -> "A Grade";
            case 8 -> "B Grade";
            case 7 -> "C Grade";
            case 6 -> "D Grade";
            default -> "Fail";
        };

        System.out.println(grade);
    }

    static void switchExpressionUsingYield() {
        int marks = 95;

        String grade = switch (marks / 10) {

            case 10, 9 -> {
                System.out.println("Excellent Performance");
                yield "A Grade";
            }

            case 8 -> {
                System.out.println("Good Performance");
                yield "B Grade";
            }

            default -> "Fail";
        };

        System.out.println(grade);
    }
}
