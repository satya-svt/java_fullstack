/*
 * Concept: Immutable Collections - Java 9
 *
 * Subtopics covered:
 * 1. Without Immutable Collections
 * 2. With List.of()
 * 3. Map.of()
 * 4. Set.of()
 * 5. Map.ofEntries()
 *
 * Note: List.of(), Set.of(), and Map.of() create unmodifiable collections.
 * Attempting to add, remove, or modify elements throws UnsupportedOperationException.
 */

import java.util.*;

public class ImmutableCollections {

    public static void main(String[] args) {
        System.out.println("=== 1. Without Immutable Collections ===");
        withoutImmutableCollections();

        System.out.println("\n=== 2. With List.of() ===");
        withListOf();

        System.out.println("\n=== 3. Map.of() ===");
        withMapOf();

        System.out.println("\n=== 4. Set.of() ===");
        withSetOf();

        System.out.println("\n=== 5. Map.ofEntries() ===");
        withMapOfEntries();
    }

    static void withoutImmutableCollections() {
        List<String> names = new ArrayList<>();

        names.add("Raghu");
        names.add("Kiran");
        names.add("Arun");

        names.add("John");

        System.out.println(names);
    }

    static void withListOf() {
        List<String> names = List.of(
            "Raghu",
            "Kiran",
            "Arun"
        );

        System.out.println(names);

        // names.add("John");
        // UnsupportedOperationException
    }

    static void withMapOf() {
        Map<Integer, String> students = Map.of(
            101, "Raghu",
            102, "Kiran",
            103, "Arun"
        );

        System.out.println(students);

        // students.put(104, "John");
        // UnsupportedOperationException
    }

    static void withSetOf() {
        Set<String> courses = Set.of(
            "Java",
            "Python",
            "JavaScript"
        );

        System.out.println(courses);
    }

    static void withMapOfEntries() {
        Map<Integer, String> students = Map.ofEntries(
            Map.entry(101, "Raghu"),
            Map.entry(102, "Kiran"),
            Map.entry(103, "Arun")
        );

        System.out.println(students);
    }
}
