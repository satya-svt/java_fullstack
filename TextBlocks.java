/*
 * Concept: Text Blocks - Java 15
 *
 * Subtopics covered:
 * 1. JSON Without Text Blocks
 * 2. JSON With Text Blocks
 * 3. SQL Query - Without Text Blocks
 * 4. SQL Query - With Text Blocks
 *
 * Note: Text Blocks simplify multiline string creation using triple quotes (""").
 */

public class TextBlocks {

    public static void main(String[] args) {
        System.out.println("=== 1. Without Text Blocks ===");
        withoutTextBlocks();

        System.out.println("\n=== 2. With Text Blocks ===");
        withTextBlocks();

        System.out.println("\n=== 3. SQL Query - Without Text Blocks ===");
        sqlWithoutTextBlocks();

        System.out.println("\n=== 4. SQL Query - With Text Blocks ===");
        sqlWithTextBlocks();
    }

    static void withoutTextBlocks() {
        String json = "{\n" +
                      "    \"name\": \"Raghu\",\n" +
                      "    \"age\": 26,\n" +
                      "    \"course\": \"Java\"\n" +
                      "}";

        System.out.println(json);
    }

    static void withTextBlocks() {
        String json = """
                {
                    "name": "Raghu",
                    "age": 26,
                    "course": "Java"
                }
                """;

        System.out.println(json);
    }

    static void sqlWithoutTextBlocks() {
        String query = "SELECT * FROM students " +
                       "WHERE marks > 80 " +
                       "ORDER BY marks DESC";

        System.out.println(query);
    }

    static void sqlWithTextBlocks() {
        String query = """
                SELECT *
                FROM students
                WHERE marks > 80
                ORDER BY marks DESC
                """;

        System.out.println(query);
    }
}
