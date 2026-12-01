/*
 * Concept: Additional Modern Java APIs - Java 10 & Java 11
 *
 * Subtopics covered:
 * 1. List.copyOf() - Java 10
 * 2. Set.copyOf() - Java 10
 * 3. Map.copyOf() - Java 10
 * 4. Optional.isEmpty() - Java 11
 */

import java.util.*;

public class AdditionalModernJavaAPIs {

    public static void main(String[] args) {
        System.out.println("=== 1. List.copyOf() - Java 10 ===");
        listCopyOf();

        System.out.println("\n=== 2. Set.copyOf() - Java 10 ===");
        setCopyOf();

        System.out.println("\n=== 3. Map.copyOf() - Java 10 ===");
        mapCopyOf();

        System.out.println("\n=== 4. Optional.isEmpty() - Java 11 ===");
        optionalIsEmpty();
    }

    static void listCopyOf() {
        List<String> original = new ArrayList<>();

        original.add("Java");
        original.add("Python");

        List<String> copy = List.copyOf(original);

        System.out.println(copy);

        // copy.add("React");
        // UnsupportedOperationException
    }

    static void setCopyOf() {
        Set<String> original = new HashSet<>();

        original.add("Java");
        original.add("Python");

        Set<String> copy = Set.copyOf(original);

        System.out.println(copy);
    }

    static void mapCopyOf() {
        Map<Integer, String> original = new HashMap<>();

        original.put(101, "Raghu");
        original.put(102, "Kiran");

        Map<Integer, String> copy = Map.copyOf(original);

        System.out.println(copy);
    }

    static void optionalIsEmpty() {
        Optional<String> name = Optional.empty();

        if (name.isEmpty()) {
            System.out.println("Name is not available");
        }
    }
}
