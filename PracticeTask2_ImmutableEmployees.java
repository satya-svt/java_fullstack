/*
 * Practice Task 2 - Immutable Employee Data
 *
 * Requirements:
 * 1. Create an employee collection using List.of(), Map.of(), and Set.of().
 * 2. Store employee names.
 * 3. Store employee IDs and names.
 * 4. Display all records.
 * 5. Try modifying the collections and observe UnsupportedOperationException.
 */

import java.util.List;
import java.util.Map;
import java.util.Set;

public class PracticeTask2_ImmutableEmployees {

    public static void main(String[] args) {
        List<String> employeeNames = List.of("Raghu", "Kiran", "Arun");

        Map<Integer, String> employeeDirectory = Map.of(
            101, "Raghu",
            102, "Kiran",
            103, "Arun"
        );

        Set<String> departments = Set.of("Engineering", "HR", "Finance");

        System.out.println("Employee Names (List.of): " + employeeNames);
        System.out.println("Employee Directory (Map.of): " + employeeDirectory);
        System.out.println("Departments (Set.of): " + departments);

        try {
            employeeNames.add("John");
        } catch (UnsupportedOperationException e) {
            System.out.println("List modification failed as expected: " + e);
        }

        try {
            employeeDirectory.put(104, "John");
        } catch (UnsupportedOperationException e) {
            System.out.println("Map modification failed as expected: " + e);
        }

        try {
            departments.add("Sales");
        } catch (UnsupportedOperationException e) {
            System.out.println("Set modification failed as expected: " + e);
        }
    }
}
